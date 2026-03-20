package ru.mrrybkin.executable.goal;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.handler.state.goal.ChangeGoalSprintStateHandler;
import ru.mrrybkin.service.CreateGoalForSessionService;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.session.data.AccountSessionDto;

/** Исполнитель для хендлера {@link ChangeGoalSprintStateHandler} */
@Service
@RequiredArgsConstructor
public class ChangeGoalSprintStateExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final MessageService messageService;
    private final CreateGoalForSessionService createGoalForSessionService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        return StateResult.reply(messageService.getMessage(MessageKey.CHANGE_GOAL_SPRINT_START));
    }

    @Override
    @LogMethodAround
    public StateResult execute(String text, String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));

        if (sessionDto.getSprintGoal() == null) {
            return extractSprintGoalByListSession(text, sessionDto);
        }
        // Ввести текст
        var stateResult =
                createGoalForSessionService.setDescription(
                        text, sessionDto, MessageKey.CREATE_GOAL_SPRINT_NUMBER_POINTS_ALL);
        if (stateResult.isPresent()) return stateResult.get();
        // Ввести количество требуемых шагов для завершения
        stateResult =
                createGoalForSessionService.setRequiredSteps(
                        text, sessionDto, MessageKey.CREATE_GOAL_SPRINT_NUMBER_POINTS_COMPLETED);
        if (stateResult.isPresent()) return stateResult.get();
        // Ввести количество завершенных шагов
        createGoalForSessionService.setCompletedSteps(text, sessionDto, null);

        var sprintGoalDto = sessionDto.getSprintGoal();
        sessionDto.getSprintDto().getSprintGoals().add(sprintGoalDto);
        sessionDto.setSprintGoal(null);
        accountSessionService.save(sessionDto);

        return StateResult.transition(new Transition(State.CHANGE_GOAL_SPRINT, State.SHOW_ALL_GOAL));
    }

    private StateResult extractSprintGoalByListSession(String text, AccountSessionDto sessionDto) {
        try {
            var listGoals = sessionDto.getSprintDto().getSprintGoals();
            listGoals.remove(Integer.parseInt(text) - 1);
            sessionDto.setSprintGoal(new SprintGoalDto());
            accountSessionService.save(sessionDto);
            return StateResult.reply(messageService.getMessage(MessageKey.CREATE_GOAL_SPRINT_TEXT));
        } catch (NumberFormatException e) {
            return StateResult.reply(messageService.getMessage(ErrorKey.ERROR_PARSE_NUMBER));
        } catch (IndexOutOfBoundsException e) {
            return StateResult.reply(messageService.getMessage(ErrorKey.ERROR_NOT_FOUND_INDEX));
        }
    }
}
