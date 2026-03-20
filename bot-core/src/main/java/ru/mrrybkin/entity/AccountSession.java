package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import ru.mrrybkin.enums.State;

/** Entity сессия пользователя */
@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AccountSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Id пользователя в tg */
    @Column(name = "user_tg_id", nullable = false, unique = true)
    private Long userTgId;

    /** Текущее состояние пользователя */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private State status;

    /** Цель спринта json */
    @Column(columnDefinition = "TEXT")
    private String sprintGoal;

    /** Спринт */
    @Column(columnDefinition = "TEXT")
    private String sprintDto;

    /** Временные данные json */
    @Column(columnDefinition = "TEXT")
    private String attributesJson;

    /** Последнее обновление сессии */
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Builder
    public AccountSession(
            Long userTgId,
            State status,
            String attributesJson,
            LocalDateTime updatedAt,
            String sprintDto,
            String sprintGoal) {
        this.userTgId = userTgId;
        this.status = status;
        this.attributesJson = attributesJson;
        this.updatedAt = updatedAt;
        this.sprintDto = sprintDto;
        this.sprintGoal = sprintGoal;
    }
}
