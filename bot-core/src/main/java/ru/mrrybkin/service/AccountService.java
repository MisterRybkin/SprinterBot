package ru.mrrybkin.service;

import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import ru.mrrybkin.dto.AccountDto;
import ru.mrrybkin.entity.Account;

/** Сервис для управления учетными записями пользователей. */
public interface AccountService {

    /**
     * Создаёт новую учетную запись для пользователя, если она ещё не существует.
     *
     * @param tgId идентификатор пользователя в Telegram. (уникальный для пользователя).
     * @return созданный аккаунт
     */
    Account createAccount(Long tgId);

    /**
     * Ищет учетную запись по tgId. Возвращает Dto
     *
     * @param tgId идентификатор пользователя в Telegram.
     * @return {@link Optional}, содержащий {@link AccountDto}, если найден.
     */
    Optional<AccountDto> findByTgId(Long tgId);

    /**
     * Ищет учетную запись по tgId. Служебный метод.
     *
     * @param tgId tgId
     * @return {@link Account}, если найден.
     */
    Optional<Account> findAccountByTgId(Long tgId);

    /**
     * Удаляет учетную запись по tgId.
     *
     * @param tgId идентификатор пользователя в Telegram.
     */
    void deleteAccount(Long tgId);

    /**
     * Возвращает список всех учетных записей.
     *
     * @return список {@link AccountDto}.
     */
    List<AccountDto> findAll();

    /**
     * Вернуть текущую таймзону аккаунта
     *
     * @param id идентификатор пользователя
     * @return таймзона
     */
    ZoneId getAccountTimeZone(Long id);
}
