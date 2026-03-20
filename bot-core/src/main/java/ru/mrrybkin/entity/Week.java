package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

/** Неделя */
@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Week {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Начало недели */
    @ToString.Include
    @Column(nullable = false)
    private LocalDate startDate;

    /** Конец недели */
    @ToString.Include
    @Column(nullable = false)
    private LocalDate endDate;

    /** Спринт */
    @ManyToOne
    @JoinColumn(name = "sprint_id", nullable = false)
    private Sprint sprint;

    @OneToMany(
            mappedBy = "week",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<WeeklyGoal> weeklyGoal = new ArrayList<>();
}
