package ru.mrrybkin.handler.state.sprint;

import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.BotStateHandler;
import ru.mrrybkin.handler.StateResult;

/** Handler состояния {@link State#CREATE_SPRINT} */
@Component
public class CreateSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.CREATE_SPRINT;

    private final Map<Command, Transition> commandHandlers =
            Map.of(Command.START, new Transition(STATE, State.START));

    private final BotStateExecutable botStateExecutable;

    public CreateSprintStateHandler(
            @Qualifier("createSprintStateExecutable") BotStateExecutable botStateExecutable) {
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

    @Override
    public StateResult execute(String text, String tgId) {
        return botStateExecutable.execute(text, tgId);
    }
}
