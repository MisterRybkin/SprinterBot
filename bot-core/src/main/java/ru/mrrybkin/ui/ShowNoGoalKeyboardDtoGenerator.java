package ru.mrrybkin.ui;

import java.util.List;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.ButtonKey;
import ru.mrrybkin.service.MessageService;

/** Генерация клавиатуры для отображения целей, когда целей нет */
@Service
public class ShowNoGoalKeyboardDtoGenerator extends AbstractKeyboardDtoGenerator {

    public ShowNoGoalKeyboardDtoGenerator(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected List<List<String>> getRows() {
        return List.of(
                List.of(messageService.getMessage(ButtonKey.CREATE_GOAL_SPRINT_BUTTON)),
                List.of(messageService.getMessage(ButtonKey.RETURN_IN_MAIN)));
    }
}
