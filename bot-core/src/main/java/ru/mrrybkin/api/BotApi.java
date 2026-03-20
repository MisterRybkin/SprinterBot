package ru.mrrybkin.api;

import ru.mrrybkin.dto.BotRequest;
import ru.mrrybkin.dto.BotResponse;

/** Интерфейс для подключения модуля api */
public interface BotApi {
    /**
     * Метод выполнения команд бота
     *
     * @param request - запрос
     * @return - ответ
     */
    BotResponse apply(BotRequest request);
}
