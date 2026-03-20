package ru.mrrybkin.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.mrrybkin.entity.Sprint;

/** Репозиторий для работы с {@link Sprint} */
public interface SprintRepository extends JpaRepository<Sprint, Long> {
    /**
     * Получить все Спринты {@link Sprint} привязанный к аккаунту пользователя {@link
     * ru.mrrybkin.entity.Account}
     *
     * @param accountId id аккаунта
     * @return все спринты пользователя
     */
    List<Sprint> findByAccount_Id(Long accountId);

    /**
     * Найти активный спринт аккаунта по id аккаунта и текущей дате
     *
     * @param accountId id аккаунта
     * @param today текущая дата
     * @return запись о спринте в БД
     */
    @Query(
            "select s from Sprint s where s.account.id = :accountId and :today between s.startDate and s.endDate")
    Optional<Sprint> findActiveByAccountIdAndDate(
            @Param("accountId") Long accountId, @Param("today") LocalDate today);
}
