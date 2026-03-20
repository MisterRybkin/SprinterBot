package ru.mrrybkin.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.mapper.SprintMapper;
import ru.mrrybkin.repository.SprintRepository;
import ru.mrrybkin.service.AccountService;
import ru.mrrybkin.service.SprintGoalService;
import ru.mrrybkin.service.SprintService;
import ru.mrrybkin.utils.JsonHelper;

/** impl of {@link SprintService} */
@Slf4j
@Service
@RequiredArgsConstructor
public class SprintServiceImpl implements SprintService {
    private final SprintRepository sprintRepository;
    private final AccountService accountService;
    private final SprintGoalService sprintGoalService;
    private final SprintMapper sprintMapper;
    private final JsonHelper jsonHelper;

    @Transactional
    @Override
    @LogMethodAround
    public void createSprint(SprintDto sprintDto) {
        try {
            var sprint = sprintMapper.toSprint(sprintDto);
            var optAccount = accountService.findAccountByTgId(sprintDto.getTgId());
            var account = optAccount.orElseGet(() -> accountService.createAccount(sprintDto.getTgId()));
            sprint.setAccount(account);
            var sprintEntity = sprintRepository.saveAndFlush(sprint);
            var sprintGoals = sprintDto.getSprintGoals();
            if (CollectionUtils.isNotEmpty(sprintGoals)) {
                sprintGoals.forEach(entity -> entity.setSprintId(sprintEntity.getId()));
                sprintGoalService.createAll(sprintGoals);
            }
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка при создании спринта " + e.getMessage(), e, ErrorKey.ERROR_UNIVERSAL);
        }
    }

    @Override
    @LogMethodAround
    public List<SprintDto> readSprints(Long accountId) {
        var sprintList = sprintRepository.findByAccount_Id(accountId);
        log.info("Список спринтов пользователя: {}", jsonHelper.toJson(sprintList));

        return sprintMapper.toSprintDtoList(sprintList);
    }

    @Override
    @LogMethodAround
    public Optional<SprintDto> readActiveSprint(Long accountId) {
        var accountTimeZone = accountService.getAccountTimeZone(accountId);
        var today = LocalDate.now(accountTimeZone);

        var sprint = sprintRepository.findActiveByAccountIdAndDate(accountId, today);

        if (sprint.isEmpty()) return Optional.empty();

        var listGoals = sprintGoalService.readAll(sprint.get().getId());
        var sprintDto = sprintMapper.toSprintDto(sprint.get());
        sprintDto.setSprintGoals(listGoals);
        log.info("Активный спринт найден: {}", sprintDto);
        return Optional.of(sprintDto);
    }

    @Override
    @Transactional
    @LogMethodAround
    public void updateSprint(SprintDto sprintDto) {
        try {
            var optSprint = sprintRepository.findById(sprintDto.getId());
            var sprint =
                    optSprint.orElseThrow(
                            () ->
                                    new NotFoundException(
                                            String.format("Спринт не найден %s", sprintDto.getId()),
                                            ErrorKey.ERROR_UNIVERSAL));

            var newSprint = sprintMapper.toSprint(sprintDto);
            sprint.setStartDate(newSprint.getStartDate());
            sprint.setEndDate(newSprint.getEndDate());

            if (CollectionUtils.isNotEmpty(sprintDto.getSprintGoals())) {
                sprintGoalService.updateAll(sprintDto.getSprintGoals(), sprintDto.getId());
            }

            sprintRepository.saveAndFlush(sprint);
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка при обновлении спринта " + e.getMessage(), e, ErrorKey.ERROR_UNIVERSAL);
        }
    }

    @Override
    @Transactional
    @LogMethodAround
    public void deleteSprint(Long id) {
        try {
            sprintRepository.deleteById(id);
        } catch (DataAccessException e) {
            if (sprintRepository.existsById(id)) {
                throw new TechnicalRuntimeException(
                        "Не удалось удалить спринт", e, ErrorKey.ERROR_UNIVERSAL);
            }
        }
    }

    @Override
    public boolean existSprint(Long id) {
        if (id == null) return false;
        return sprintRepository.existsById(id);
    }
}
