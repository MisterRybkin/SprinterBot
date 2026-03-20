package ru.mrrybkin.session;

import java.util.Optional;
import ru.mrrybkin.session.data.AccountSessionDto;

/**
 * Интерфейс для управления хранением пользовательских сессий.
 *
 * <p>Определяет базовые операции для получения, сохранения и удаления сессии пользователя по его
 * уникальному идентификатору.
 */
public interface AccountSessionStorage {

    /**
     * Возвращает сессию пользователя по её идентификатору.
     *
     * @param userTgId уникальный идентификатор пользователя в телеграм (не null)
     * @return объект {@link Optional} с сессией пользователя, если она существует; пустой {@link
     *     Optional}, если сессия не найдена
     */
    Optional<AccountSessionDto> get(Long userTgId);

    /**
     * Сохраняет или обновляет сессию пользователя.
     *
     * <p>Если сессия с таким идентификатором уже существует, она должна быть заменена. Реализация
     * должна обеспечивать потокобезопасность при одновременных вызовах.
     *
     * @param session объект сессии пользователя, который необходимо сохранить (не null)
     * @throws IllegalArgumentException если переданный session равен null
     */
    void save(AccountSessionDto session);

    /**
     * Удаляет сессию пользователя из хранилища.
     *
     * <p>После вызова этого метода последующие вызовы {@link #get(Long)} с тем же userTgId должны
     * возвращать пустой {@link Optional}.
     *
     * @param userTgId уникальный идентификатор пользователя в tg, чью сессию нужно удалить (не null)
     */
    void clear(Long userTgId);
}
