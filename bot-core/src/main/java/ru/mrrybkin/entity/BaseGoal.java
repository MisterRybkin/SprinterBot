package ru.mrrybkin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import java.math.BigDecimal;
import lombok.*;
import ru.mrrybkin.enums.GoalStatus;

/** Базовая сущность целей */
@Getter
@Setter
@MappedSuperclass
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public abstract class BaseGoal {
    /** Описание цели */
    @ToString.Include
    @Column(nullable = false)
    private String description;

    /** Количество требуемых шагов */
    @Column(precision = 10, scale = 2, nullable = false)
    @ToString.Include
    private BigDecimal requiredSteps;

    /** Количество завершённых шагов */
    @Column(precision = 10, scale = 2)
    @ToString.Include
    private BigDecimal completedSteps;

    /** Единица измерения шагов */
    @ToString.Include private String unit;

    @Enumerated(EnumType.STRING)
    @ToString.Include
    private GoalStatus status;

    protected BaseGoal(
            String description, BigDecimal requiredSteps, BigDecimal completedSteps, String unit) {
        this.description = description;
        this.requiredSteps = requiredSteps;
        this.completedSteps = completedSteps;
        this.unit = unit;
    }
}
