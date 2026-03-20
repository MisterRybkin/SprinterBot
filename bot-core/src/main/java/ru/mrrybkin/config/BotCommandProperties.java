package ru.mrrybkin.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Класс для хранения настроек команд бота */
@Getter
@Setter
@ConfigurationProperties(prefix = "bot.command")
public class BotCommandProperties {

    /** Префикс для команд бота. */
    private String prefix = "/";
}
