package ru.mrrybkin.keyboard.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import ru.mrrybkin.dto.KeyboardDto;
import ru.mrrybkin.keyboard.KeyboardGenerated;

/** impl of {@link KeyboardGenerated} */
@Slf4j
@Component
@RequiredArgsConstructor
public class KeyboardGeneratedImpl implements KeyboardGenerated {

    private static final String KEYBOARD_ERROR = "Сообщить об ошибке";

    @Override
    public ReplyKeyboardMarkup generate(KeyboardDto keyboardDto) {
        log.debug("Генерация ReplyKeyboardMarkup из keyboardDto {}", keyboardDto);

        List<KeyboardRow> rows = new ArrayList<>();
        try {
            Map<String, List<String>> mapRows = keyboardDto.getKeyboard();

            rows =
                    mapRows.values().stream()
                            .map(
                                    strings -> {
                                        var keyboardRow = new KeyboardRow();
                                        keyboardRow.addAll(strings);
                                        return keyboardRow;
                                    })
                            .toList();
        } catch (Exception e) {
            log.error("Ошибка преобразования Json для ReplyKeyboardMarkup:{}", e.getMessage(), e);
            rows.add(new KeyboardRow(KEYBOARD_ERROR));
        }

        log.debug("Результат генерации клавиатуры ReplyKeyboardMarkup: {}", rows);
        return ReplyKeyboardMarkup.builder()
                .keyboard(rows)
                .resizeKeyboard(true)
                .oneTimeKeyboard(true)
                .build();
    }
}
