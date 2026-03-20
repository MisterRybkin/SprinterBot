package ru.mrrybkin.executable.sprint;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.ui.ChangeSprintKeyboardDtoGenerator;

/** Исполнитель для хендлера {@link ru.mrrybkin.handler.state.sprint.ChangeSprintStateHandler} */
@Service
@RequiredArgsConstructor
public class ChangeSprintStateExecutable implements BotStateExecutable {

    private final ChangeSprintKeyboardDtoGenerator keyboardDtoGenerator;
    private final MessageService messageService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        return StateResult.replyWithKeyboard(
                messageService.getMessage(MessageKey.CHANGE_SPRINT),
                keyboardDtoGenerator.generateKeyboardDto());
    }
}
