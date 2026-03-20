package ru.mrrybkin.session.data;

import java.util.HashMap;
import java.util.Map;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.enums.State;

/** Сессия пользователя */
@Getter
@Setter
@Builder
@ToString
public class AccountSessionDto {
    /** Id в БД сессии пользователя */
    private Long sessionId;

    /** Состояние */
    private State state;

    /** Цель спринта */
    private SprintGoalDto sprintGoal;

    // FIXME как на счет разных сегментов сессии? есть смысл?
    /** Спринт */
    private SprintDto sprintDto;

    /** Доп.аттрибуты */
    @Builder.Default private Map<String, Object> attributes = new HashMap<>();

    /** Id пользователя tg */
    private Long userTgId;
}
