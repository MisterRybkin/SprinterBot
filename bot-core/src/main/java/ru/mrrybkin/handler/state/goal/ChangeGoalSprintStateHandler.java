package ru.mrrybkin.handler.state.goal;

import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.BotStateHandler;
import ru.mrrybkin.handler.StateResult;

/** Хендлер состояния {@link State#CHANGE_GOAL_SPRINT} */
@Service
public class ChangeGoalSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.CHANGE_GOAL_SPRINT;

    private final Map<Command, Transition> commandTransitions =
            Map.of(Command.START, new Transition(STATE, State.START));

    private final BotStateExecutable botStateExecutor;

    public ChangeGoalSprintStateHandler(
            @Qualifier("changeGoalSprintStateExecutable") BotStateExecutable botStateExecutor) {
        this.botStateExecutor = botStateExecutor;
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return botStateExecutor.onEnter(tgId);
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandTransitions;
    }

    @Override
    public StateResult execute(String text, String tgId) {
        return botStateExecutor.execute(text, tgId);
    }
}
