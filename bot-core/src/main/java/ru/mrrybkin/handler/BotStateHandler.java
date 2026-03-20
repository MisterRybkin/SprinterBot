package ru.mrrybkin.handler;

import jakarta.annotation.Nullable;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundCommandException;

/** Абстрактный класс обработчик состояний бота */
@Component
@RequiredArgsConstructor
public abstract class BotStateHandler {
    /**
     * Получить состояние
     *
     * @return состояние
     */
    public abstract State getState();

    /**
     * Метод выполняется при входе в состояние
     *
     * @param tgId id пользователя в tg
     * @return результат
     */
    public StateResult onEnter(String tgId) {
        return StateResult.empty();
    }

    /**
     * Метод для общения с пользователем
     *
     * @param text текст от пользователя
     * @param tgId id пользователя в tg
     * @return опциональный ответ
     */
    public StateResult execute(@Nullable String text, String tgId) {
        return StateResult.empty();
    }

    /**
     * Метод для изменения состояния пользователя
     *
     * @param command команда перехода
     * @throws NotFoundCommandException не найдена команда
     * @return переход
     */
    @LogMethodAround
    public Transition move(Command command) throws NotFoundCommandException {
        if (command == null) return null;

        var commandTransitions = getCommandTransitions();
        if (commandTransitions.containsKey(command)) {
            return commandTransitions.get(command);
        }
        throw new NotFoundCommandException(
                "Не найдена команда:" + command.getValue(), ErrorKey.ERROR_NOT_FOUND_COMMAND);
    }

    /**
     * Вернуть Map команд и переходов
     *
     * @return map key - команда, value - переход
     */
    public abstract Map<Command, Transition> getCommandTransitions();
}
