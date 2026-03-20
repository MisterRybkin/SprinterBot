package ru.mrrybkin.handler.state.goal;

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

/** Хендлер для стейта {@link State#DELETE_GOAL} */
@Service
public class DeleteGoalStateHandler extends BotStateHandler {
    private final State STATE = State.DELETE_GOAL;

    private final Map<Command, Transition> commandTransitions =
            Map.of(Command.START, new Transition(STATE, State.START));

    private final BotStateExecutable executable;

    public DeleteGoalStateHandler(
            @Qualifier("deleteGoalStateExecutable") BotStateExecutable executable) {
        this.executable = executable;
    }

    @Override
    public State getState() {
        return STATE;
    }

    @Override
    public StateResult onEnter(String tgId) {
        return executable.onEnter(tgId);
    }

    @Override
    public StateResult execute(@Nullable String text, String tgId) {
        var result = executable.execute(text, tgId);
        if (result.hasTransition()) {
            return StateResult.transition(new Transition(STATE, State.SHOW_ALL_GOAL));
        }
        return result;
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandTransitions;
    }
}
