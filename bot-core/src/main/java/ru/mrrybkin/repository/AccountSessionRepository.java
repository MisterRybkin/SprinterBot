package ru.mrrybkin.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.mrrybkin.entity.AccountSession;

/** Репозиторий для {@link AccountSession} */
public interface AccountSessionRepository extends JpaRepository<AccountSession, Long> {
    /**
     * Найти пользователя по id telegram
     *
     * @param userTgId id tg
     * @return сессия пользователя
     */
    Optional<AccountSession> findByUserTgId(Long userTgId);

    /**
     * Удалить сессию пользователя по id telegram
     *
     * @param userTgId id tg
     */
    void deleteByUserTgId(Long userTgId);
}
