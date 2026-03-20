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

/** Хендлер состояния {@link State#CREATE_GOAL_SPRINT} */
@Service
public class CreateGoalSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.CREATE_GOAL_SPRINT;

    private final Map<Command, Transition> commandTransitions =
            Map.of(Command.START, new Transition(STATE, State.START));

    private final BotStateExecutable botStateExecutable;

    public CreateGoalSprintStateHandler(
            @Qualifier("createGoalSprintExecutable") BotStateExecutable botStateExecutable) {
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
        return commandTransitions;
    }

    @Override
    public StateResult execute(String text, String tgId) {
        return botStateExecutable.execute(text, tgId);
    }
}
