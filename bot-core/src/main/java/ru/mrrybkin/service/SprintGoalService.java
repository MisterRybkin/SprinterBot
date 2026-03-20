package ru.mrrybkin.service;

import java.util.List;
import java.util.Optional;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.entity.SprintGoal;

/** Сервис для работы с {@link SprintGoal} */
public interface SprintGoalService {

    /**
     * Создать все цели из списка
     *
     * @param sprintGoalDtos спикок dtos целей
     * @return созданные цели
     */
    List<SprintGoal> createAll(List<SprintGoalDto> sprintGoalDtos);

    /**
     * Создать цель спринта
     *
     * @param sprintGoalDto данные цели спринта {@link SprintGoalDto}
     * @return созданная цель спринта {@link SprintGoalDto}
     */
    SprintGoal create(SprintGoalDto sprintGoalDto);

    /**
     * Прочитать цель спринта по идентификатору
     *
     * @param id идентификатор цели спринта
     * @return цель спринта, если найдена
     */
    Optional<SprintGoalDto> read(Long id);

    /**
     * Получить все цели спринта
     *
     * @param sprintId id спринта
     * @return список целей
     */
    List<SprintGoalDto> readAll(Long sprintId);

    /**
     * Обновить цель спринта
     *
     * @param sprintGoalDto данные цели спринта {@link SprintGoalDto}
     * @return обновлённая цель спринта {@link SprintGoalDto}
     */
    SprintGoalDto update(SprintGoalDto sprintGoalDto);

    /**
     * Обновить все цели спринта
     *
     * @param goalDtos данные целей спринта {@link SprintGoalDto}
     * @param sprintId id спринта
     */
    void updateAll(List<SprintGoalDto> goalDtos, Long sprintId);

    /**
     * Удалить цель спринта по идентификатору
     *
     * @param id идентификатор цели спринта
     */
    void delete(Long id);
}
