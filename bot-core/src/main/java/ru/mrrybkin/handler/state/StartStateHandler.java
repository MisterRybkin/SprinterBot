package ru.mrrybkin.handler.state;

import jakarta.annotation.Nullable;
import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.BotStateHandler;
import ru.mrrybkin.handler.StateResult;

/** Хендлер состояния {@link State#START StartState} */
@Service
public class StartStateHandler extends BotStateHandler {

    private static final State STATE = State.START;

    private final Map<Command, Transition> commandHandlers =
            Map.of(
                    Command.START,
                    new Transition(STATE, State.START),
                    Command.CREATE_SPRINT,
                    new Transition(STATE, State.CREATE_SPRINT),
                    Command.SHOW_ACTIVE_SPRINT,
                    new Transition(STATE, State.SHOW_ACTIVE_SPRINT),
                    Command.SHOW_ALL_SPRINT,
                    new Transition(STATE, State.SHOW_ALL_SPRINT));

    private final BotStateExecutable botStateExecutable;

    public StartStateHandler(
            @Qualifier("startStateExecutable") BotStateExecutable botStateExecutable) {
        this.botStateExecutable = botStateExecutable;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return botStateExecutable.onEnter(tgId);
    }

    @Override
    public StateResult execute(@Nullable String text, String tgId) {
        return botStateExecutable.onEnter(tgId);
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandHandlers;
    }
}
