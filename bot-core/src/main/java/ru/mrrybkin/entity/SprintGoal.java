package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

/** Цели спринта */
@Entity
@Table(name = "sprint_goal")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true, callSuper = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
public class SprintGoal extends BaseGoal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Спринт */
    @ManyToOne
    @JoinColumn(name = "sprint_id", nullable = false)
    private Sprint sprint;

    @Builder
    public SprintGoal(
            String description,
            BigDecimal requiredSteps,
            BigDecimal completedSteps,
            String unit,
            Sprint sprint) {
        super(description, requiredSteps, completedSteps, unit);
        this.sprint = sprint;
    }
}
