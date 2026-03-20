package ru.mrrybkin.entity;

import jakarta.persistence.*;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

/** Аккаунт пользователя */
@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    /** Id пользователя в телеграмме */
    @ToString.Include
    @Column(nullable = false, unique = true, name = "tg_id")
    private Long tgId;

    /** Имя пользователя */
    @ToString.Include private String username;

    @ToString.Include private ZoneId timezone;

    /** Список спринтов */
    @OneToMany(
            mappedBy = "account",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<Sprint> sprints = new ArrayList<>();

    @Builder
    public Account(Long tgId, String username, ZoneId timezone) {
        this.tgId = tgId;
        this.username = username;
        this.timezone = timezone;
    }
}
