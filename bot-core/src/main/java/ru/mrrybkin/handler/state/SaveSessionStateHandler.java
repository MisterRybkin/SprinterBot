package ru.mrrybkin.handler.state;

import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.BotStateHandler;
import ru.mrrybkin.handler.StateResult;

/** Хендлер для состояния {@link State#SAVE_SESSION } */
@Service
public class SaveSessionStateHandler extends BotStateHandler {

    private final State STATE = State.SAVE_SESSION;

    private final BotStateExecutable botStateExecutable;

    private final Map<Command, Transition> commandHandlers =
            Map.of(Command.START, new Transition(STATE, State.START));

    public SaveSessionStateHandler(
            @Qualifier("saveSessionStateExecutable") BotStateExecutable botStateExecutable) {
        this.botStateExecutable = botStateExecutable;
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return botStateExecutable.onEnter(tgId);
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandHandlers;
    }
}
