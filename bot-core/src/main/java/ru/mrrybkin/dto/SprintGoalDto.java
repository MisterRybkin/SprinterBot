package ru.mrrybkin.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mrrybkin.entity.SprintGoal;
import ru.mrrybkin.enums.GoalStatus;

/** Dto для {@link SprintGoal} */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SprintGoalDto {

    /** Id цели спринта */
    private Long id;

    /** Описание цели */
    private String description;

    /** Количество требуемых шагов */
    private BigDecimal requiredSteps;

    /** Количество завершённых шагов */
    private BigDecimal completedSteps;

    // FIXME удалить
    /** Единица измерения шагов */
    private String unit;

    /** Статус цели */
    private GoalStatus status;

    /** Id спринта */
    private Long sprintId;

    /**
     * To string
     *
     * @return строка представление
     */
    public String toString() {
        return String.format(
                "%s - %s/%s",
                description,
                completedSteps != null ? completedSteps.stripTrailingZeros().toPlainString() : "0",
                requiredSteps != null ? requiredSteps.stripTrailingZeros().toPlainString() : "0");
    }
}
