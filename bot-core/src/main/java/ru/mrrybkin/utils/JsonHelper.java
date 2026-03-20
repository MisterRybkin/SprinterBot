package ru.mrrybkin.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.TechnicalRuntimeException;

/** Класс для работы с Json */
@Slf4j
@Component
@RequiredArgsConstructor
public class JsonHelper {

    private final ObjectMapper mapper;

    /**
     * Сериализует объект в компактный JSON (без отступов).
     *
     * @param obj сериализуемый объект
     * @return json
     */
    public String toCompactJson(Object obj) {
        if (obj == null) return null;
        try {
            return mapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("Ошибка сериализации в компактный JSON: {}", e.getMessage());
            return Objects.toString(obj);
        }
    }

    /**
     * Сериализует объект в читаемый JSON (с отступами)
     *
     * @param obj сериализуемый объект
     * @return json
     */
    public String toJson(Object obj) {
        if (obj == null) return null;
        try {
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (Exception e) {
            log.error("Ошибка формирования Json: {}", e.getMessage());
            return Objects.toString(obj);
        }
    }

    /**
     * Метод преобразует Json в объект
     *
     * @param json Json
     * @param clazz класс объекта
     * @param <T> тип
     * @return объект
     * @throws TechnicalRuntimeException ошибка парсинга
     */
    public <T> T fromJson(String json, Class<T> clazz) {
        if (json == null) return null;
        T obj;
        try {
            obj = mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка преобразования Json в объект", e, ErrorKey.ERROR_UNIVERSAL);
        }
        return obj;
    }

    /**
     * Метод преобразует JSON-строку в Map
     *
     * @param json строка в формате JSON
     * @return map с данными
     * @throws TechnicalRuntimeException если JSON некорректен или парсинг невозможен
     */
    public Map<String, Object> fromJsonToMap(String json) {
        if (json == null) return Map.of();
        try {
            return mapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            throw new TechnicalRuntimeException(
                    "Ошибка преобразования Json в Map<String, Object>", e, ErrorKey.ERROR_UNIVERSAL);
        }
    }
}
