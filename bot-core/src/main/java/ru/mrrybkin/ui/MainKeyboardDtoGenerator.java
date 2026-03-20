package ru.mrrybkin.ui;

import static ru.mrrybkin.enums.key.ButtonKey.*;
import static ru.mrrybkin.enums.key.ButtonKey.RETURN_IN_MAIN;

import java.util.List;
import org.springframework.stereotype.Component;
import ru.mrrybkin.service.MessageService;

/** Генератор для главного меню */
@Component
public class MainKeyboardDtoGenerator extends AbstractKeyboardDtoGenerator {

    public MainKeyboardDtoGenerator(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public List<List<String>> getRows() {
        return List.of(
                List.of(messageService.getMessage(START_SHOW_ACTIVE_SPRINT)),
                List.of(
                        messageService.getMessage(START_CREATE_SPRINT),
                        messageService.getMessage(START_SHOW_ALL_SPRINT)),
                List.of(messageService.getMessage(RETURN_IN_MAIN)));
    }
}
