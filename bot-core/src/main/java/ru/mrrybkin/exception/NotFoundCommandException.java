package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Ошибка - команда не найдена */
public class NotFoundCommandException extends NotFoundException {

    public NotFoundCommandException(String message, TextKey textKey, String... args) {
        super(message, textKey, args);
    }

    public NotFoundCommandException(
            String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause, textKey, args);
    }
}
