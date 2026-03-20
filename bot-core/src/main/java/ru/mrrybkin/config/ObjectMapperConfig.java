package ru.mrrybkin.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Конфигурация ObjectMapper */
@Configuration
public class ObjectMapperConfig {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper()
                // для корректного парсинга дат
                .registerModule(new JavaTimeModule())
                // игнорирует поля null
                .setSerializationInclusion(JsonInclude.Include.NON_NULL)
                // Не превращать даты в числа (Например LocalDateTime -> long)
                .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                // Не выбрасывать ошибку, если есть неизвестные поля
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                // Генерирует JSON более читаемыми с отступами
                .configure(SerializationFeature.INDENT_OUTPUT, true);
    }
}
