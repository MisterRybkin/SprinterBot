package ru.mrrybkin.handler.state.sprint;

import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.BotStateHandler;
import ru.mrrybkin.handler.StateResult;

/** Хендлер для состояния {@link State#CHANGE_SPRINT} */
@Service
public class ChangeSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.CHANGE_SPRINT;

    private final Map<Command, Transition> commandTransitions =
            Map.of(
                    Command.CHANGE_GOAL_SPRINT,
                    new Transition(STATE, State.SHOW_ALL_GOAL),
                    Command.CHANGE_DATE_SPRINT,
                    new Transition(STATE, State.CHANGE_DATE_SPRINT),
                    Command.START,
                    new Transition(STATE, State.START));

    private final BotStateExecutable botStateExecutable;

    public ChangeSprintStateHandler(
            @Qualifier("changeSprintStateExecutable") BotStateExecutable botStateExecutable) {
        this.botStateExecutable = botStateExecutable;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return botStateExecutable.onEnter(tgId);
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandTransitions;
    }
}
