package ru.mrrybkin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mrrybkin.entity.WeeklyGoal;

/** Репозиторий для работы с сущностью {@link WeeklyGoal} */
public interface WeeklyGoalRepository extends JpaRepository<WeeklyGoal, Long> {}
