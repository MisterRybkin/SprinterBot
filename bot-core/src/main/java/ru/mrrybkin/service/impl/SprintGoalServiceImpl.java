package ru.mrrybkin.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.entity.SprintGoal;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.mapper.SprintGoalMapper;
import ru.mrrybkin.repository.SprintGoalRepository;
import ru.mrrybkin.service.SprintGoalService;

/** impl of {@link SprintGoalService} */
@Slf4j
@Service
@RequiredArgsConstructor
public class SprintGoalServiceImpl implements SprintGoalService {

    private final SprintGoalRepository sprintGoalRepository;
    private final SprintGoalMapper sprintGoalMapper;

    @Override
    @Transactional
    @LogMethodAround
    public List<SprintGoal> createAll(List<SprintGoalDto> sprintGoalDtos) {
        if (sprintGoalDtos == null) {
            return List.of();
        }
        var listEntity = sprintGoalMapper.toListEntity(sprintGoalDtos);
        sprintGoalRepository.saveAllAndFlush(listEntity);
        return listEntity;
    }

    @Override
    @Transactional
    @LogMethodAround
    public SprintGoal create(SprintGoalDto sprintGoalDto) {
        if (sprintGoalDto == null) {
            return null;
        }
        try {
            SprintGoal sprintGoal = sprintGoalMapper.toEntity(sprintGoalDto);
            return sprintGoalRepository.saveAndFlush(sprintGoal);
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка при создании цели спринта " + e.getMessage(), e, ErrorKey.ERROR_UNIVERSAL);
        }
    }

    @Override
    @LogMethodAround
    public Optional<SprintGoalDto> read(Long id) {
        Optional<SprintGoal> sprintGoal = sprintGoalRepository.findById(id);
        return sprintGoal.map(sprintGoalMapper::toDto);
    }

    @Override
    public List<SprintGoalDto> readAll(Long sprintId) {
        var listGoals = sprintGoalRepository.findAllBySprintId(sprintId);
        if (CollectionUtils.isEmpty(listGoals)) return List.of();

        return sprintGoalMapper.toListDtoEntity(listGoals);
    }

    @Override
    @Transactional
    @LogMethodAround
    public SprintGoalDto update(SprintGoalDto sprintGoalDto) {
        try {
            var optGoal = sprintGoalRepository.findById(sprintGoalDto.getId());
            var goal =
                    optGoal.orElseThrow(
                            () ->
                                    new NotFoundException(
                                            String.format("Цель спринта не найдена %s", sprintGoalDto.getId()),
                                            ErrorKey.ERROR_UNIVERSAL));

            SprintGoal newGoal = sprintGoalMapper.toEntity(sprintGoalDto);

            goal.setDescription(newGoal.getDescription());
            goal.setRequiredSteps(newGoal.getRequiredSteps());
            goal.setCompletedSteps(newGoal.getCompletedSteps());
            goal.setUnit(newGoal.getUnit());
            goal.setStatus(newGoal.getStatus());

            SprintGoal saved = sprintGoalRepository.saveAndFlush(goal);
            return sprintGoalMapper.toDto(saved);
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка при обновлении цели спринта " + e.getMessage(), e, ErrorKey.ERROR_UNIVERSAL);
        }
    }

    @Override
    @Transactional
    @LogMethodAround
    public void updateAll(List<SprintGoalDto> goalDtos, Long sprintId) {
        var existingGoals = sprintGoalRepository.findAllBySprintId(sprintId);

        var existingMap = existingGoals.stream().collect(Collectors.toMap(SprintGoal::getId, g -> g));

        var incomingIds = new HashSet<Long>();

        for (SprintGoalDto dto : goalDtos) {

            if (dto.getId() != null) {
                incomingIds.add(dto.getId());

                var entity = existingMap.get(dto.getId());
                if (entity == null) {
                    throw new NotFoundException("Цель не найдена: " + dto.getId(), ErrorKey.ERROR_UNIVERSAL);
                }

                entity.setDescription(dto.getDescription());
                entity.setRequiredSteps(dto.getRequiredSteps());
                entity.setCompletedSteps(dto.getCompletedSteps());
                entity.setUnit(dto.getUnit());
                entity.setStatus(dto.getStatus());

            } else {
                dto.setSprintId(sprintId);
                var newEntity = sprintGoalMapper.toEntity(dto);
                sprintGoalRepository.save(newEntity);
            }
        }

        // 🔴 Удаление лишних
        for (var existing : existingGoals) {
            if (!incomingIds.contains(existing.getId())) {
                sprintGoalRepository.delete(existing);
            }
        }
    }

    @Override
    @Transactional
    @LogMethodAround
    public void delete(Long id) {
        try {
            sprintGoalRepository.deleteById(id);
        } catch (DataAccessException e) {
            if (sprintGoalRepository.existsById(id)) {
                throw new TechnicalRuntimeException(
                        "Не удалось удалить цель спринта", e, ErrorKey.ERROR_UNIVERSAL);
            }
        }
    }
}
