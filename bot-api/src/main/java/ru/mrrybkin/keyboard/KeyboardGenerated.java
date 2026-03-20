package ru.mrrybkin.keyboard;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import ru.mrrybkin.dto.KeyboardDto;

/** Генератор клавиатуры */
public interface KeyboardGenerated {
    /**
     * Генерирует {@link ReplyKeyboardMarkup} клавиатуру по входящему keyboardDto
     *
     * @param keyboardDto список строк для текстовых кнопок
     * @return клавиатура
     */
    ReplyKeyboardMarkup generate(KeyboardDto keyboardDto);
}
