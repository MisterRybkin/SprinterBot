package ru.mrrybkin.ui;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ru.mrrybkin.dto.KeyboardDto;
import ru.mrrybkin.service.MessageService;

/** Генератор для DTO клавиатуры */
public abstract class AbstractKeyboardDtoGenerator {

    protected MessageService messageService;

    /**
     * Генерация клавиатуры для главного меню
     *
     * @return dto
     */
    public KeyboardDto generateKeyboardDto() {
        var rows = getRows();
        Map<String, List<String>> keyboard = new LinkedHashMap<>();
        for (int i = 0; i < rows.size(); i++) {
            keyboard.put("row" + (i + 1), rows.get(i));
        }
        return KeyboardDto.builder().keyboard(keyboard).build();
    }

    /**
     * Вернуть строки кнопок для клавиатуры
     *
     * @return строки кнопок
     */
    protected abstract List<List<String>> getRows();
}
