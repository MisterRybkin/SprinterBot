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

/** Хендлер для {@link State#SHOW_ALL_GOAL} */
@Service
public class ShowAllGoalSprintStateHandler extends BotStateHandler {

    private static final State STATE = State.SHOW_ALL_GOAL;

    private final Map<Command, Transition> commandTransitions =
            Map.of(
                    Command.CREATE_GOAL_SPRINT,
                    new Transition(STATE, State.CREATE_GOAL_SPRINT),
                    Command.CHANGE_GOAL_SPRINT,
                    new Transition(STATE, State.CHANGE_GOAL_SPRINT),
                    Command.SAVE_AND_EXIT,
                    new Transition(STATE, State.SAVE_SESSION),
                    Command.DELETE_GOAL,
                    new Transition(STATE, State.DELETE_GOAL),
                    Command.START,
                    new Transition(STATE, State.START));

    private final BotStateExecutable executable;

    public ShowAllGoalSprintStateHandler(
            @Qualifier("showAllGoalSprintStateExecutable") BotStateExecutable executable) {
        this.executable = executable;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return executable.onEnter(tgId);
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandTransitions;
    }

    @Override
    public StateResult execute(String text, String tgId) {
        return executable.execute(text, tgId);
    }
}
