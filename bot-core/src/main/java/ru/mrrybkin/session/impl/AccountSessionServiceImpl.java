package ru.mrrybkin.session.impl;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mrrybkin.aspect.LogDebugMethodAround;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.session.AccountSessionStorage;
import ru.mrrybkin.session.data.AccountSessionDto;

/** impl {@link AccountSessionService} */
@Slf4j
@Service
@RequiredArgsConstructor
public class AccountSessionServiceImpl implements AccountSessionService {

    private final AccountSessionStorage storage;

    @LogMethodAround
    @Override
    public Optional<State> getCurrentAccountState(String userTgId) {
        var accountDto = storage.get(Long.valueOf(userTgId));

        return accountDto.map(AccountSessionDto::getState);
    }

    @Override
    @Transactional
    @LogMethodAround
    public void moveState(Transition transition, String userTgId) {
        var accountDto =
                storage
                        .get(Long.valueOf(userTgId))
                        .orElseThrow(
                                () ->
                                        new NotFoundException(
                                                "Сессия пользователя не найдена. Id: " + userTgId,
                                                ErrorKey.ERROR_UNIVERSAL));

        var state = accountDto.getState();
        if (state == transition.from()) {
            accountDto.setState(transition.to());
            storage.save(accountDto);
            return;
        }

        throw new IllegalStateException(
                "Невозможно перейти из состояния " + state + " в состояние " + transition.to());
    }

    @Override
    @Transactional
    @LogDebugMethodAround
    public void createSessionIfNotExist(String userTgId) {
        Long tgId = Long.valueOf(userTgId);
        var sessionOpt = storage.get(tgId);

        if (sessionOpt.isEmpty()) {
            log.debug("Будет создана новая сессия пользователя tgId {}", userTgId);

            storage.save(AccountSessionDto.builder().userTgId(tgId).state(State.START).build());
        }
    }

    @Override
    public void cleanSessionIfStart(String userTgId) {
        var sessionOpt = storage.get(Long.valueOf(userTgId));

        if (sessionOpt.isPresent() && State.START.equals(sessionOpt.get().getState())) {
            var sessionDto = sessionOpt.get();
            sessionDto.setSprintDto(null);
            sessionDto.setSprintGoal(null);
            sessionDto.setAttributes(null);
            storage.save(sessionDto);
        }
    }

    @Override
    public AccountSessionDto get(Long userTgId) throws NotFoundException {
        var accountSessionDtoOpt = storage.get(userTgId);
        return accountSessionDtoOpt.orElseThrow(
                () ->
                        new NotFoundException("Не найдена сессия по id:" + userTgId, ErrorKey.ERROR_UNIVERSAL));
    }

    @Override
    public void save(AccountSessionDto session) {
        storage.save(session);
    }

    @Override
    public void clear(Long userTgId) {
        storage.clear(userTgId);
    }
}
