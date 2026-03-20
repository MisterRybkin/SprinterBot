package ru.mrrybkin.handler;

import jakarta.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Builder;
import ru.mrrybkin.dto.KeyboardDto;
import ru.mrrybkin.engine.Transition;

/**
 * Результат обработки входящего события state machine. Содержит ответ пользователю, переход
 * состояния или json-клавиатуры
 */
@Builder
public record StateResult(
        @Nullable String reply, @Nullable Transition transition, @Nullable KeyboardDto keyboard) {

    /**
     * Создаёт результат только с ответом пользователю
     *
     * @param reply текст ответа пользователю
     * @return результат
     */
    public static StateResult reply(String reply) {
        return new StateResult(reply, null, null);
    }

    /**
     * Создаёт результат только с переходом
     *
     * @param transition переход в другое состояние
     * @return результат
     */
    public static StateResult transition(Transition transition) {
        return new StateResult(null, transition, null);
    }

    /**
     * Создает пустой объект
     *
     * @return пустой объект
     */
    public static StateResult empty() {
        return new StateResult(null, null, null);
    }

    /**
     * Создаёт результат с ответом и клавиатурой. Каждый элемент rows — строка кнопок.
     *
     * @param reply текст ответа пользователю
     * @param rows строки кнопок (каждый элемент — список кнопок в строке)
     * @return результат
     */
    @Deprecated
    public static StateResult replyWithKeyboard(String reply, List<List<String>> rows) {
        Map<String, List<String>> keyboard = new LinkedHashMap<>();
        for (int i = 0; i < rows.size(); i++) {
            keyboard.put("row" + (i + 1), rows.get(i));
        }
        var keyboardDto = KeyboardDto.builder().keyboard(keyboard).build();
        return new StateResult(reply, null, keyboardDto);
    }

    /**
     * Создаёт результат с ответом и клавиатурой.
     *
     * @param reply текст для пользователя
     * @param keyboard dto клавиатуры
     * @return результат
     */
    public static StateResult replyWithKeyboard(String reply, KeyboardDto keyboard) {
        return new StateResult(reply, null, keyboard);
    }

    /**
     * Есть ответ пользователю
     *
     * @return true/false
     */
    public boolean hasReply() {
        return reply != null;
    }

    /**
     * Есть переход в другое состояние
     *
     * @return true/false
     */
    public boolean hasTransition() {
        return transition != null;
    }

    /**
     * Есть json клавиатура
     *
     * @return true/false
     */
    public boolean hasKeyboard() {
        return keyboard != null;
    }
}
