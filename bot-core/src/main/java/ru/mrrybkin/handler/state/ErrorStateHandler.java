package ru.mrrybkin.handler.state;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.ui.AbstractKeyboardDtoGenerator;

/** Handler состояния {@link State#ERROR} */
@Slf4j
@Service
public class ErrorStateHandler {

    private final MessageService messageService;
    private final AbstractKeyboardDtoGenerator keyboardDtoGenerator;
    private final AccountSessionService accountSessionService;

    private static final State state = State.ERROR;

    public ErrorStateHandler(
            MessageService messageService,
            @Qualifier("mainKeyboardDtoGenerator") AbstractKeyboardDtoGenerator keyboardDtoGenerator,
            AccountSessionService accountSessionService) {
        this.messageService = messageService;
        this.keyboardDtoGenerator = keyboardDtoGenerator;
        this.accountSessionService = accountSessionService;
    }

    public State getState() {
        return state;
    }

    /**
     * Выполняет обработку исключения
     *
     * @param cause исключение
     * @param tgId пользователя в tg
     * @return результат
     */
    public StateResult execute(Exception cause, String tgId) {
        log.error(cause.getMessage(), cause);
        if (cause instanceof TechnicalRuntimeException ex) {
            return StateResult.reply(messageService.getMessage(ex.getTextKey(), ex.getArgs().toArray()));
        }
        accountSessionService.clear(Long.valueOf(tgId));
        return StateResult.replyWithKeyboard(
                messageService.getMessage(ErrorKey.ERROR_UNIVERSAL),
                keyboardDtoGenerator.generateKeyboardDto());
        // FIXME
        // пока не знаю зачем state ERROR, сделаю просто метод
        // один метод для текста универсального и очищения сессии
        // другой для контролируемого вывода

        // еще кстати Леха подсказал сохранятся ошибки в базу, чтобы не листать их в логах
    }
}
