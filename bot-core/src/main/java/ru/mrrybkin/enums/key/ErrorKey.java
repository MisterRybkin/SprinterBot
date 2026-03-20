package ru.mrrybkin.enums.key;

/** Ключи для сообщений об ошибках */
public enum ErrorKey implements TextKey {
    ERROR_COMMAND("error.command"),
    ERROR_PARSE_DATE("error.parse.date"),
    ERROR_PARSE_NUMBER("error.parse.number"),
    ERROR_NOT_FOUND_INDEX("error.not.found.index"),
    ERROR_UNIVERSAL("error.universal"),
    ERROR_NOT_FOUND_COMMAND("error.not.found.command"),
    ERROR_INVALID_DATE_RANGE("error.invalid.date.range"),
    ERROR_NOT_FOUND_ACTIVE_SPRINT("error.not.found.active.sprint"),
    ;

    private final String key;

    ErrorKey(String key) {
        this.key = key;
    }

    @Override
    public String key() {
        return key;
    }
}
