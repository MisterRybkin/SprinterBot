package ru.mrrybkin.dto;

import lombok.*;
import org.apache.commons.lang3.StringUtils;

/** Ответ бота */
@Getter
@Setter
@Builder
@AllArgsConstructor
public class BotResponse {
    /** Текст ответа */
    private String reply;

    /** Клавиатура в виде Json, где key - номер строки, value - List.of(названия кнопок) */
    private KeyboardDto keyboard;

    public String getReply() {
        return reply == null ? StringUtils.EMPTY : reply;
    }

    /**
     * Есть ли текст ответа
     *
     * @return true/false
     */
    public boolean hasReply() {
        return StringUtils.isNotBlank(reply);
    }

    /**
     * Есть ли клавиатура
     *
     * @return true/false
     */
    public boolean hasKeyboard() {
        return keyboard != null;
    }

    /**
     * Проверяет, что объект не является пустым — хотя бы одно поле содержит данные.
     *
     * @return true, если есть текст ответа или клавиатура; false, если оба поля пустые
     */
    public boolean hasEmpty() {
        return !hasReply() && !hasKeyboard();
    }
}
