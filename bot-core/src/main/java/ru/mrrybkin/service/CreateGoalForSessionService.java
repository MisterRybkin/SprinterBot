package ru.mrrybkin.service;

import jakarta.annotation.Nullable;
import java.util.Optional;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.session.data.AccountSessionDto;

/** Сервис для создания целей */
public interface CreateGoalForSessionService {

    /**
     * Метод для установки описания цели
     *
     * @param text входящий текст
     * @param sessionDto объект сессии
     * @param messageKey ключ сообщения для отправки пользователю
     * @return результат
     */
    Optional<StateResult> setDescription(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey);

    /**
     * Метод для установки типа шагов
     *
     * @param text входящий текст
     * @param sessionDto объект сессии
     * @param messageKey ключ сообщения для отправки пользователю
     * @return результат
     */
    Optional<StateResult> setUnit(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey);

    /**
     * Метод для установки количества требуемых шагов для завершения
     *
     * @param text входящий текст
     * @param sessionDto объект сессии
     * @param messageKey ключ сообщения для отправки пользователю
     * @return результат
     */
    Optional<StateResult> setRequiredSteps(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey);

    /**
     * Метод для установки количества завершенных шагов
     *
     * @param text входящий текст
     * @param sessionDto объект сессии
     * @param messageKey ключ сообщения для отправки пользователю
     * @return результат
     */
    Optional<StateResult> setCompletedSteps(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey);
}
