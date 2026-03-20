package ru.mrrybkin.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/** Запрос на бота */
@Getter
@Setter
@Builder
public class BotRequest {
    /** Текст от пользователя */
    private String text;

    /** Идентификатор пользователя */
    private String userId;
}
