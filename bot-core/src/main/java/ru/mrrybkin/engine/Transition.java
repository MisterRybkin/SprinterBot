package ru.mrrybkin.engine;

import ru.mrrybkin.enums.State;

/**
 * Класс переходов состояния
 *
 * @param from Из какого состояния выполнен переход
 * @param to В какое состояние выполнен переход
 */
public record Transition(State from, State to) {
    /**
     * Создать пустой Transition
     *
     * @return пустой переход
     */
    public static Transition empty() {
        return new Transition(null, null);
    }
}
