package ru.mrrybkin.exception;

import java.util.List;
import lombok.Getter;
import ru.mrrybkin.enums.key.TextKey;

/** Техническая runtime ошибка */
@Getter
public class TechnicalRuntimeException extends RuntimeException {

    private final TextKey textKey;
    private final List<String> args;

    public TechnicalRuntimeException(String message, TextKey textKey, String... args) {
        super(message);
        this.textKey = textKey;
        this.args = args != null ? List.of(args) : List.of();
    }

    public TechnicalRuntimeException(
            String message, Throwable cause, TextKey textKey, String... args) {
        super(message, cause);
        this.textKey = textKey;
        this.args = args != null ? List.of(args) : List.of();
    }
}
