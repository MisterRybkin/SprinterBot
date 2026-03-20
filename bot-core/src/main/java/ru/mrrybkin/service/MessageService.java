package ru.mrrybkin.service;

import jakarta.annotation.Nullable;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.TextKey;

/** Сервис для работы с сообщениями для пользователя */
@Service
public class MessageService {

    private final MessageSource messageSource;

    public MessageService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    /**
     * Получить значение текста по ключу.
     *
     * @param key ключ
     * @param args опциональные аргументы для вставки в строку (Привет, {0}! Сегодня {1}.)
     * @return искомая строка
     * @throws NoSuchMessageException если строка не найдена
     */
    public String get(String key, @Nullable Object... args) throws NoSuchMessageException {
        return messageSource.getMessage(key, args, Locale.getDefault());
    }

    /**
     * Возвращает сообщение по ключу
     *
     * @param key ключ
     * @param args опциональные аргументы для вставки в строку (Привет, {0}! Сегодня {1}.)
     * @return вернуть сообщение по ключу
     */
    public String getMessage(TextKey key, @Nullable Object... args) {
        return get(key.key(), args);
    }
}
