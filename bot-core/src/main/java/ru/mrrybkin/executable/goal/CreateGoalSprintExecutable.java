package ru.mrrybkin.executable.goal;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.handler.state.goal.CreateGoalSprintStateHandler;
import ru.mrrybkin.service.CreateGoalForSessionService;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;

/** Исполнитель для хендлера {@link CreateGoalSprintStateHandler} */
@Service
@RequiredArgsConstructor
public class CreateGoalSprintExecutable implements BotStateExecutable {

    private final CreateGoalForSessionService createGoalForSessionService;
    private final AccountSessionService accountSessionService;
    private final MessageService messageService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));
        sessionDto.setSprintGoal(new SprintGoalDto());
        accountSessionService.save(sessionDto);
        return StateResult.reply(
                String.format(
                        "%s.\n%s",
                        messageService.getMessage(MessageKey.CREATE_GOAL_SPRINT),
                        messageService.getMessage(MessageKey.CREATE_GOAL_SPRINT_TEXT)));
    }

    @Override
    @LogMethodAround
    public StateResult execute(String text, String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));
        // Ввести текст
        var stateResult =
                createGoalForSessionService.setDescription(
                        text, sessionDto, MessageKey.CREATE_GOAL_SPRINT_NUMBER_POINTS_ALL);
        if (stateResult.isPresent()) return stateResult.get();
        // Ввести количество требуемых шагов для завершения
        createGoalForSessionService.setRequiredSteps(
                text, sessionDto, MessageKey.CREATE_GOAL_SPRINT_NUMBER_POINTS_COMPLETED);

        var sprintGoalDto = sessionDto.getSprintGoal();
        sessionDto.getSprintDto().getSprintGoals().add(sprintGoalDto);
        sessionDto.setSprintGoal(null);
        accountSessionService.save(sessionDto);

        return StateResult.builder()
                .reply(messageService.getMessage(MessageKey.CREATE_GOAL_SPRINT_FINISH))
                .transition(new Transition(State.CREATE_GOAL_SPRINT, State.SHOW_ALL_GOAL))
                .build();
    }
}
