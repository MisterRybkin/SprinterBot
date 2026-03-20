package ru.mrrybkin.exception;

import ru.mrrybkin.enums.key.TextKey;

/** Ошибка при выборе неверного диапазона дат */
public class InvalidDateRangeException extends TechnicalRuntimeException {

    public InvalidDateRangeException(String message, TextKey text, String... args) {
        super(message, text, args);
    }
}
