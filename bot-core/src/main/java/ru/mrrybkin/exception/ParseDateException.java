package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Ошибка не верного формата даты */
public class ParseDateException extends TechnicalRuntimeException {
    public ParseDateException(String message, TextKey text, String... args) {
        super(message, text, args);
    }

    public ParseDateException(String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause, textKey, args);
    }
}
