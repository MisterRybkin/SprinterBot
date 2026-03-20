package ru.mrrybkin.executable.goal;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.ui.ShowAllGoalKeyboardDtoGenerator;
import ru.mrrybkin.ui.ShowNoGoalKeyboardDtoGenerator;

/** Исполнитель для {@link ru.mrrybkin.handler.state.goal.ShowAllGoalSprintStateHandler} */
@Service
@RequiredArgsConstructor
public class ShowAllGoalSprintStateExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final ShowAllGoalKeyboardDtoGenerator keyboardDtoGenerator;
    private final ShowNoGoalKeyboardDtoGenerator noGoalKeyboardDtoGenerator;
    private final MessageService messageService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        // Вывести все цели спринта
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));
        var strGoals =
                IntStream.range(0, sessionDto.getSprintDto().getSprintGoals().size())
                        .mapToObj(
                                i -> (i + 1) + ". " + sessionDto.getSprintDto().getSprintGoals().get(i).toString())
                        .collect(Collectors.joining(",\n"));
        if (strGoals.isEmpty()) {
            return StateResult.replyWithKeyboard(
                    messageService.getMessage(MessageKey.NO_GOALS),
                    noGoalKeyboardDtoGenerator.generateKeyboardDto());
        }
        return StateResult.replyWithKeyboard(strGoals, keyboardDtoGenerator.generateKeyboardDto());
    }
}
