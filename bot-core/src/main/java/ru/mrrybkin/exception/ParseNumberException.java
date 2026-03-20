package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Ошибка преобразования введенного числа */
public class ParseNumberException extends TechnicalRuntimeException {

    public ParseNumberException(String message, TextKey textKey, String... args) {
        super(message, textKey, args);
    }

    public ParseNumberException(String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause, textKey, args);
    }
}
