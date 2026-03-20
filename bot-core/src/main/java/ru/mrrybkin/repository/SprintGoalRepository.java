package ru.mrrybkin.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.mrrybkin.entity.SprintGoal;

/** Репозиторий для работы с {@link SprintGoal} */
public interface SprintGoalRepository extends JpaRepository<SprintGoal, Long> {
    /**
     * Получить все цели по id спринта
     *
     * @param sprintId id спринта
     * @return список целей
     */
    List<SprintGoal> findAllBySprintId(Long sprintId);
}
