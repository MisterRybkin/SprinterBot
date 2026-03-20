package ru.mrrybkin.ui;

import java.util.List;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.ButtonKey;
import ru.mrrybkin.service.MessageService;

/** Генератор клавиатуры для активного спринта */
@Service
public class ActiveSprintKeyboardDtoGenerator extends AbstractKeyboardDtoGenerator {

    public ActiveSprintKeyboardDtoGenerator(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected List<List<String>> getRows() {
        return List.of(
                List.of(messageService.getMessage(ButtonKey.CHANGE_SPRINT_BUTTON)),
                List.of(messageService.getMessage(ButtonKey.SAVE_AND_EXIT)),
                List.of(messageService.getMessage(ButtonKey.RETURN_IN_MAIN)));
    }
}
