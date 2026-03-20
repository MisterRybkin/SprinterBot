package ru.mrrybkin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ru.mrrybkin.config.BotCommandProperties;

/**
 * @author mrybkin
 */
@EnableConfigurationProperties(BotCommandProperties.class)
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
