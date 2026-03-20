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

/** Handler команды SHOW_ACTIVE_SPRINT */
@Component
public class ShowActiveSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.SHOW_ACTIVE_SPRINT;

    private final Map<Command, Transition> commandHandlers =
            Map.of(
                    Command.START,
                    new Transition(STATE, State.START),
                    Command.CHANGE_SPRINT,
                    new Transition(STATE, State.CHANGE_SPRINT),
                    Command.SAVE_AND_EXIT,
                    new Transition(STATE, State.SAVE_SESSION));

    private final BotStateExecutable executable;

    public ShowActiveSprintStateHandler(
            @Qualifier("showActiveSprintStateExecutable") BotStateExecutable executable) {
        this.executable = executable;
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandHandlers;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return executable.onEnter(tgId);
    }
}
