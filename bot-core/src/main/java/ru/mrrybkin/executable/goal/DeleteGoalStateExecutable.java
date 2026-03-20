package ru.mrrybkin.executable.goal;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;

/** Исполнитель для хендлера {@link ru.mrrybkin.handler.state.goal.DeleteGoalStateHandler} */
@Service
@RequiredArgsConstructor
public class DeleteGoalStateExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final MessageService messageService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        return StateResult.reply(messageService.getMessage(MessageKey.DELETE_GOAL_SPRINT_START));
    }

    @Override
    @LogMethodAround
    public StateResult execute(String text, String tgId) {
        var sessionDto = accountSessionService.get(Long.parseLong(tgId));
        try {
            var listGoals = sessionDto.getSprintDto().getSprintGoals();
            listGoals.remove(Integer.parseInt(text) - 1);
            accountSessionService.save(sessionDto);
            return StateResult.transition(Transition.empty());
        } catch (NumberFormatException e) {
            return StateResult.reply(messageService.getMessage(ErrorKey.ERROR_PARSE_NUMBER));
        }
    }
}
