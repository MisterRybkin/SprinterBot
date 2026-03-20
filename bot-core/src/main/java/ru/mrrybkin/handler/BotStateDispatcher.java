package ru.mrrybkin.handler;

import jakarta.annotation.Nullable;
import ru.mrrybkin.enums.Command;

/** */
public interface BotStateDispatcher {
    /**
     * Обращение диспетчера к выполнению нужного хендлера в зависимости от состояния пользователя при
     * входе в состояние
     *
     * @param tgId id пользователя в tg
     * @return результат
     */
    StateResult dispatchEnter(String tgId);

    /**
     * Обращение диспетчера к выполнению нужного хендлера в зависимости от состояния пользователя
     *
     * @param text текст от пользователя
     * @param tgId id пользователя
     * @return опциональный результат
     */
    StateResult dispatchExecute(@Nullable String text, String tgId);

    /**
     * Обращение диспетчера к нужному хендлеру в зависимости от состояния пользователя ввод
     * пользователем команды
     *
     * @param command команда от пользователя
     * @param tgID id пользователя
     * @return переход состояния
     */
    StateResult dispatchCommand(Command command, String tgID);
}
