package ru.mrrybkin.handler.state;

import java.util.Map;
import org.springframework.stereotype.Component;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.handler.BotStateHandler;

/** Handler команды SHOW_ALL_SPRINT */
@Component
public class ShowAllSprintStateHandler extends BotStateHandler {

    private static final State state = State.SHOW_ALL_SPRINT;

    private final Map<Command, Transition> commandHandlers =
            Map.of(
                    Command.DELETE_SPRINT,
                    new Transition(state, State.DELETE_SPRINT),
                    Command.RETURN,
                    new Transition(state, State.START));

    @Override
    public State getState() {
        return state;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandHandlers;
    }
}
