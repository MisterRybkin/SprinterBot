package ru.mrrybkin.handler;

import jakarta.annotation.Nullable;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundStateException;
import ru.mrrybkin.session.AccountSessionService;

/** Диспетчер обработки команд */
@Service
public class BotStateDispatcherImpl implements BotStateDispatcher {

    private final Map<State, BotStateHandler> handlersMap;
    private final AccountSessionService accountSessionService;

    public BotStateDispatcherImpl(
            List<BotStateHandler> handlerList, AccountSessionService accountSessionService) {
        this.handlersMap = buildHandlersMap(handlerList);
        this.accountSessionService = accountSessionService;
    }

    @Override
    public StateResult dispatchEnter(String tgId) {
        var handler = selectionHandler(tgId);
        return handler.onEnter(tgId);
    }

    @Override
    public StateResult dispatchExecute(@Nullable String text, String tgId) {
        var handler = selectionHandler(tgId);
        return handler.execute(text, tgId);
    }

    @Override
    public StateResult dispatchCommand(Command command, String tgID) {
        var handler = selectionHandler(tgID);
        return StateResult.transition(handler.move(command));
    }

    private BotStateHandler selectionHandler(String userId) {
        Optional<State> currentState = accountSessionService.getCurrentAccountState(userId);
        State state =
                currentState.orElseThrow(
                        () ->
                                new NotFoundStateException(
                                        "Отсутствует состояние у пользователя: " + userId, ErrorKey.ERROR_UNIVERSAL));

        var handler = handlersMap.get(state);
        if (handler == null) {
            throw new NotFoundStateException(
                    "Отсутствует обработчик для состояния: " + state, ErrorKey.ERROR_UNIVERSAL);
        }
        return handler;
    }

    private static Map<State, BotStateHandler> buildHandlersMap(List<BotStateHandler> handlerList) {
        var map = new EnumMap<State, BotStateHandler>(State.class);
        for (BotStateHandler handler : handlerList) {
            var state = handler.getState();
            if (state == null) {
                throw new NotFoundStateException(
                        "Хендлер " + handler.getClass().getName() + " вернул null state",
                        ErrorKey.ERROR_UNIVERSAL);
            }
            var prevValue = map.putIfAbsent(state, handler);
            if (prevValue != null) {
                throw new IllegalStateException(
                        "Дублирование state в хендлерах "
                                + state
                                + ": "
                                + prevValue.getClass().getName()
                                + " and "
                                + handler.getClass().getName());
            }
        }
        return Map.copyOf(map);
    }
}
