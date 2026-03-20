package ru.mrrybkin.handler.state.sprint;

import java.util.Map;
import org.springframework.stereotype.Component;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.handler.BotStateHandler;

/** Handler команды DELETE_SPRINT */
@Component
public class DeleteSprintStateHandler extends BotStateHandler {

    private static final State state = State.DELETE_SPRINT;

    private final Map<Command, Transition> commandHandlers =
            Map.of(Command.RETURN, new Transition(state, State.SHOW_ALL_SPRINT));

    private static final String RESPONSE = "Меню удаления спринта.";

    @Override
    public State getState() {
        return state;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandHandlers;
    }
}
