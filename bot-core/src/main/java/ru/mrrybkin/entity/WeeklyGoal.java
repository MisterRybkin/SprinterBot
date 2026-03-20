package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

/** Недельные цели */
@Entity
@Table(name = "weekly_goal")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WeeklyGoal extends BaseGoal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Неделя */
    @ManyToOne
    @JoinColumn(name = "week_id", nullable = false)
    private Week week;

    @Builder
    public WeeklyGoal(
            String description, BigDecimal requiredSteps, BigDecimal completedSteps, String unit) {
        super(description, requiredSteps, completedSteps, unit);
    }
}
