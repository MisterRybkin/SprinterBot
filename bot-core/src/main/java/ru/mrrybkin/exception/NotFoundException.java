package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Runtime ошибка поиска */
public class NotFoundException extends TechnicalRuntimeException {
    public NotFoundException(String message, TextKey textKey, String... args) {
        super(message, textKey, args);
    }

    public NotFoundException(String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause, textKey, args);
    }
}
