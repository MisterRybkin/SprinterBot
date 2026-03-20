package ru.mrrybkin.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.mrrybkin.entity.Account;

/** Репозиторий для работы с {@link Account} */
public interface AccountRepository extends JpaRepository<Account, Long> {
    /**
     * Проверяет наличие аккаунта по id телеграм
     *
     * @param tgId id телеграм
     * @return true - если аккаунт существует
     */
    boolean existsByTgId(Long tgId);

    /**
     * Возвращает аккаунт по id телеграм
     *
     * @param tgId id телеграм
     * @return Optional - аккаунт
     */
    Optional<Account> findByTgId(Long tgId);

    /**
     * Удаляет аккаунт по id телеграм
     *
     * @param tgId id телеграм
     */
    void deleteByTgId(Long tgId);
}
