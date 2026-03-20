package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Ошибка - не найдено нужно состояние */
public class NotFoundStateException extends NotFoundException {
    public NotFoundStateException(String message, TextKey textKey, String... args) {
        super(message, textKey, args);
    }

    public NotFoundStateException(String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause, textKey, args);
    }
}
