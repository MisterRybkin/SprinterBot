package ru.mrrybkin.dto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.*;

/** Обёртка для клавиатуры: */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class KeyboardDto {
    /** Собственно клавиатура: key – номер строки, value – список названий кнопок */
    private Map<String, List<String>> keyboard;

    /** Любые дополнительные атрибуты рядом с "keyboard" */
    @Builder.Default private Map<String, Object> extra = new HashMap<>();
}
