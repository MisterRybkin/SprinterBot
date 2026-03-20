package ru.mrrybkin.ui;

import java.util.List;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.ButtonKey;
import ru.mrrybkin.service.MessageService;

/** Генератор кнопок клавиатуры для меню "Показать все цели" */
@Service
public class ShowAllGoalKeyboardDtoGenerator extends AbstractKeyboardDtoGenerator {

    public ShowAllGoalKeyboardDtoGenerator(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected List<List<String>> getRows() {
        return List.of(
                List.of(
                        messageService.getMessage(ButtonKey.CREATE_GOAL_SPRINT_BUTTON),
                        messageService.getMessage(ButtonKey.CHANGE_GOAL_SPRINT),
                        messageService.getMessage(ButtonKey.DELETE_GOAL_SPRINT)),
                List.of(messageService.getMessage(ButtonKey.SAVE_AND_EXIT)),
                List.of(messageService.getMessage(ButtonKey.RETURN_IN_MAIN)));
    }
}
