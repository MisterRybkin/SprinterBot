package ru.mrrybkin.handler.state.sprint;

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

/** Хендлер дял состояния {@link State#CHANGE_DATE_SPRINT} */
@Service
public class ChangeDateSprintHandler extends BotStateHandler {

    private static final State STATE = State.CHANGE_DATE_SPRINT;

    private final Map<Command, Transition> commandTransitions =
            Map.of(Command.START, new Transition(STATE, State.SHOW_ACTIVE_SPRINT));

    private final BotStateExecutable executable;

    public ChangeDateSprintHandler(
            @Qualifier("changeDateSprintExecutable") BotStateExecutable executable) {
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
        return executable.execute(text, tgId);
    }

    @Override
    public Map<Command, Transition> getCommandTransitions() {
        return commandTransitions;
    }
}
