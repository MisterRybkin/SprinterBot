package ru.mrrybkin.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import ru.mrrybkin.enums.key.ButtonKey;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundCommandException;

/** Enum с командами */
@RequiredArgsConstructor
public enum Command {
    START("/start", ButtonKey.RETURN_IN_MAIN),
    CREATE_SPRINT("/create_sprint", ButtonKey.START_CREATE_SPRINT),
    CHANGE_SPRINT("/change_sprint", ButtonKey.CHANGE_SPRINT_BUTTON),
    SHOW_ACTIVE_SPRINT("/show_active_sprint", ButtonKey.START_SHOW_ACTIVE_SPRINT),
    SHOW_ALL_SPRINT("/show_all_sprint", ButtonKey.START_SHOW_ALL_SPRINT),

    CREATE_GOAL_SPRINT("/create_goal_sprint", ButtonKey.CREATE_GOAL_SPRINT_BUTTON),
    CHANGE_GOAL_SPRINT("/change_goal_sprint", ButtonKey.CHANGE_GOAL_SPRINT),
    CHANGE_DATE_SPRINT("/change_date_sprint", ButtonKey.CHANGE_DATE_SPRINT),
    DELETE_GOAL("/delete_goal", ButtonKey.DELETE_GOAL_SPRINT),

    DELETE_SPRINT("/delete_sprint", ButtonKey.DELETE_SPRINT),

    SAVE_AND_EXIT("/save_and_exit", ButtonKey.SAVE_AND_EXIT),
    RETURN("/return", ButtonKey.RETURN),
    ;

    @Getter private final String value;

    @Getter private final ButtonKey buttonKey;

    /**
     * Возвращает Command по строке
     *
     * @param command команда в виде строки
     * @return Command
     * @throws NotFoundCommandException ошибка распознавания команды
     * @throws IllegalArgumentException ошибка команда null
     */
    public static Command fromString(String command)
            throws NotFoundCommandException, IllegalArgumentException {
        if (command == null) {
            throw new IllegalArgumentException("Команда не может быть null");
        }
        for (Command com : Command.values()) {
            if (com.value.equalsIgnoreCase(command.trim())) {
                return com;
            }
        }
        throw new NotFoundCommandException(
                "Неизвестная команда: " + command, ErrorKey.ERROR_NOT_FOUND_COMMAND);
    }
}
