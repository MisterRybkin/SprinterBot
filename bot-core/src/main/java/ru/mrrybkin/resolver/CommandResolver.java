package ru.mrrybkin.resolver;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.config.BotCommandProperties;
import ru.mrrybkin.enums.Command;
import ru.mrrybkin.service.MessageService;

/** Обработчик комманд бота */
@Slf4j
@Service
@RequiredArgsConstructor
public class CommandResolver {

    private final BotCommandProperties properties;
    private final MessageService messageService;
    private final Map<String, Command> buttonTextToCommand = new HashMap<>();

    @PostConstruct
    void init() {
        for (Command command : Command.values()) {
            var buttonKey = command.getButtonKey();
            if (buttonKey == null) continue;
            var text = messageService.get(buttonKey.key());
            buttonTextToCommand.put(text, command);
        }
    }

    /**
     * Метод проверяет, является ли текст командой
     *
     * @param text входящий текст
     * @return команда по тексту или её отсутствие
     */
    @LogMethodAround
    public Optional<Command> resolve(String text) {
        if (text == null) return Optional.empty();
        var trimmed = text.trim();

        if (trimmed.startsWith(properties.getPrefix())) {
            try {
                return Optional.of(Command.fromString(trimmed));
            } catch (Exception ignored) {
                log.debug("Команда не найдена {}", trimmed);
            }
        }
        return Optional.ofNullable(buttonTextToCommand.get(trimmed));
    }
}
