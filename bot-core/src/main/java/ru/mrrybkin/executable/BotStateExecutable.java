package ru.mrrybkin.executable;

import ru.mrrybkin.handler.StateResult;

/** Исполнитель бизнес-логики для отдельных state */
public interface BotStateExecutable {

    /**
     * Метод исполнения логики при входе в состояние
     *
     * @param tgId id пользователя в tg
     * @return результат
     */
    default StateResult onEnter(String tgId) {
        return StateResult.empty();
    }

    /**
     * Исполнение бизнес-логики состояния
     *
     * @param text текст от пользователя
     * @param tgId id пользователя в tg
     * @return результат
     */
    default StateResult execute(String text, String tgId) {
        return StateResult.empty();
    }
}
