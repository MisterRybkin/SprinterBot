package ru.mrrybkin.service;

import java.util.List;
import java.util.Optional;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.entity.Sprint;

/** Сервис для работы с {@link Sprint} */
public interface SprintService {
    /**
     * Создает новый спринт
     *
     * @param sprintDto данные спринта {@link SprintDto}
     */
    void createSprint(SprintDto sprintDto);

    /**
     * Вернуть все спринты пользователя
     *
     * @param accountId - id пользователя
     * @return все спринты пользователя {@link SprintDto}
     */
    List<SprintDto> readSprints(Long accountId);

    /**
     * Вернуть активный спринт пользователя
     *
     * @param accountId - id пользователя
     * @return активный спринт {@link SprintDto}
     */
    Optional<SprintDto> readActiveSprint(Long accountId);

    /**
     * Изменить спринт
     *
     * @param sprintDto данные спринта {@link SprintDto}
     */
    void updateSprint(SprintDto sprintDto);

    /**
     * Удалить активный Sprint
     *
     * @param id - идентификатор спринта
     */
    void deleteSprint(Long id);

    /**
     * Проверяет существование спринта по id
     *
     * @param id id спринта
     * @return true/false - существует/нет
     */
    boolean existSprint(Long id);
}
