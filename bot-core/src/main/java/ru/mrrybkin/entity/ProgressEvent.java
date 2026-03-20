package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Событие изменения прогресса целей */
@Entity
@Table(name = "progress_event")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ProgressEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Цели спринта */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_goal_id")
    private SprintGoal sprint_goal;

    /** Цель недели */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "week_goal_id")
    private SprintGoal week_goal;

    /** Старое значение прогресса */
    @Column(nullable = false)
    @ToString.Include
    private BigDecimal oldStepsDone;

    /** Новое значение прогресса */
    @Column(nullable = false)
    @ToString.Include
    private BigDecimal newStepsDone;

    /** Время события */
    @Column(nullable = false)
    @ToString.Include
    private LocalDateTime createdAt;

    @Builder
    public ProgressEvent(BigDecimal oldStepsDone, BigDecimal newStepsDone, LocalDateTime createdAt) {
        this.oldStepsDone = oldStepsDone;
        this.newStepsDone = newStepsDone;
        this.createdAt = createdAt;
    }
}
