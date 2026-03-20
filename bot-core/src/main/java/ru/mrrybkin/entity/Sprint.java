package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

/** Спринт */
@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Sprint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Начало спринта */
    @ToString.Include
    @Column(nullable = false)
    private LocalDate startDate;

    /** Конец спринта */
    @ToString.Include
    @Column(nullable = false)
    private LocalDate endDate;

    /** Аккаунт пользователя */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @OneToMany(mappedBy = "sprint", fetch = FetchType.LAZY)
    private List<SprintGoal> goals = new ArrayList<>();

    @Builder
    public Sprint(LocalDate startDate, LocalDate endDate, Account account, List<SprintGoal> goals) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.account = account;
        this.goals = goals;
    }
}
