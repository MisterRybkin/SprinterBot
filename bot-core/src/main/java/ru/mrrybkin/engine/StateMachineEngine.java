package ru.mrrybkin.engine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.mrrybkin.dto.BotRequest;
import ru.mrrybkin.dto.BotResponse;
import ru.mrrybkin.handler.BotStateDispatcher;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.handler.state.ErrorStateHandler;
import ru.mrrybkin.resolver.CommandResolver;
import ru.mrrybkin.session.AccountSessionService;

/** Движок машины состояний */
@Slf4j
@Service
@RequiredArgsConstructor
public class StateMachineEngine {

    private final AccountSessionService accountSessionService;
    private final BotStateDispatcher botStateDispatcher;
    private final CommandResolver commandResolver;
    private final ErrorStateHandler errorStateHandler;

    /**
     * Запуск state machine
     *
     * @param request - запрос
     * @return опциональный результат
     */
    public BotResponse run(BotRequest request) {
        try {
            final var text = request.getText();
            final var userId = request.getUserId();
            // FIXME что на счёт обработки ошибок тут?

            accountSessionService.createSessionIfNotExist(userId);
            accountSessionService.cleanSessionIfStart(userId);

            var commandOpt = commandResolver.resolve(text);

            StateResult stateResult;
            if (commandOpt.isPresent()) {
                stateResult = botStateDispatcher.dispatchCommand(commandOpt.get(), userId);
            } else {
                stateResult = botStateDispatcher.dispatchExecute(text, userId);
            }

            stateResult = transition(stateResult, userId);

            log.info("Результат работы состояния: {}", stateResult);
            return BotResponse.builder()
                    .keyboard(stateResult.keyboard())
                    .reply(stateResult.reply())
                    .build();
        } catch (Exception e) {
            var stateResult = errorStateHandler.execute(e, request.getUserId());
            return BotResponse.builder()
                    .keyboard(stateResult.keyboard())
                    .reply(stateResult.reply())
                    .build();
        }
    }

    private StateResult transition(StateResult stateResult, String userId) {
        if (stateResult.hasTransition()) {
            accountSessionService.moveState(stateResult.transition(), userId);
            stateResult = botStateDispatcher.dispatchEnter(userId);
            return transition(stateResult, userId);
        }
        return stateResult;
    }
}
