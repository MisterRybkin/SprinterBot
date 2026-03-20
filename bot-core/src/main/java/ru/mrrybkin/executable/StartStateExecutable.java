package ru.mrrybkin.executable;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.ui.AbstractKeyboardDtoGenerator;

/** Сервис для {@link ru.mrrybkin.handler.state.StartStateHandler} */
@Service
public class StartStateExecutable implements BotStateExecutable {

    private final MessageService messageService;
    private final AbstractKeyboardDtoGenerator keyboardDtoGenerator;

    public StartStateExecutable(
            MessageService messageService,
            @Qualifier("mainKeyboardDtoGenerator") AbstractKeyboardDtoGenerator keyboardDtoGenerator) {
        this.messageService = messageService;
        this.keyboardDtoGenerator = keyboardDtoGenerator;
    }

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        return StateResult.replyWithKeyboard(
                messageService.getMessage(MessageKey.START_MESSAGE),
                keyboardDtoGenerator.generateKeyboardDto());
    }
}
