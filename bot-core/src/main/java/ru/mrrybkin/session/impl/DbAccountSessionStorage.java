package ru.mrrybkin.session.impl;

import java.time.LocalDateTime;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.mrrybkin.aspect.LogDebugMethodAround;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.entity.AccountSession;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.repository.AccountSessionRepository;
import ru.mrrybkin.session.AccountSessionStorage;
import ru.mrrybkin.session.data.AccountSessionDto;
import ru.mrrybkin.utils.JsonHelper;

/** Impl для БД {@link AccountSessionStorage} */
@Slf4j
@Profile("dev")
@Component
@RequiredArgsConstructor
public class DbAccountSessionStorage implements AccountSessionStorage {

    private final AccountSessionRepository accountSessionRepository;
    private final JsonHelper jsonHelper;

    @LogDebugMethodAround
    @Override
    public Optional<AccountSessionDto> get(Long userTgId) {
        if (userTgId == null) return Optional.empty();

        var sessionOpt = accountSessionRepository.findByUserTgId(userTgId);
        if (sessionOpt.isPresent()) {
            var entity = sessionOpt.get();
            var dto =
                    AccountSessionDto.builder()
                            .sessionId(entity.getId())
                            .userTgId(entity.getUserTgId())
                            .sprintDto(jsonHelper.fromJson(entity.getSprintDto(), SprintDto.class))
                            .sprintGoal(jsonHelper.fromJson(entity.getSprintGoal(), SprintGoalDto.class))
                            .attributes(jsonHelper.fromJsonToMap(entity.getAttributesJson()))
                            .state(entity.getStatus())
                            .build();
            return Optional.of(dto);
        }
        log.info("Сессия для аккаунта {} не найдена", userTgId);
        return Optional.empty();
    }

    @Override
    @LogMethodAround
    // FIXME добавить потокобезопасность
    public void save(AccountSessionDto session) {
        if (session == null) return;

        var entity =
                AccountSession.builder()
                        .userTgId(session.getUserTgId())
                        .sprintDto(jsonHelper.toCompactJson(session.getSprintDto()))
                        .sprintGoal(jsonHelper.toCompactJson(session.getSprintGoal()))
                        .attributesJson(jsonHelper.toCompactJson(session.getAttributes()))
                        .status(session.getState())
                        .updatedAt(LocalDateTime.now())
                        .build();

        entity.setId(session.getSessionId());

        accountSessionRepository.saveAndFlush(entity);
    }

    @Override
    @LogMethodAround
    @Transactional
    public void clear(Long userTgId) {
        if (userTgId == null) return;
        try {
            accountSessionRepository.deleteByUserTgId(userTgId);
        } catch (DataAccessException e) {
            if (accountSessionRepository.existsById(userTgId)) {
                throw new TechnicalRuntimeException(
                        "Не удалось удалить accountSession", e, ErrorKey.ERROR_UNIVERSAL);
            }
        }
    }
}
