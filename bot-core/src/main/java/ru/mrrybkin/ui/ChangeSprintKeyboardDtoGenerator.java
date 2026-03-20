package ru.mrrybkin.ui;

import java.util.List;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.ButtonKey;
import ru.mrrybkin.service.MessageService;

/** Генератор для клавиатуры "Изменить спринт" */
@Service
public class ChangeSprintKeyboardDtoGenerator extends AbstractKeyboardDtoGenerator {

    public ChangeSprintKeyboardDtoGenerator(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected List<List<String>> getRows() {
        return List.of(
                List.of(
                        messageService.getMessage(ButtonKey.CHANGE_DATE_SPRINT),
                        messageService.getMessage(ButtonKey.CHANGE_GOAL_SPRINT)),
                List.of(messageService.getMessage(ButtonKey.RETURN_IN_MAIN)));
    }
}
