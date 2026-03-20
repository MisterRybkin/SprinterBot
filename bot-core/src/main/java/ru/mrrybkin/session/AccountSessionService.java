package ru.mrrybkin.session;

import java.util.Optional;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.session.data.AccountSessionDto;

/** Сервис управление сессией пользователя */
public interface AccountSessionService {
    /**
     * Получить текущее состояние пользователя
     *
     * @param accountId id пользователя
     * @return состояние
     */
    Optional<State> getCurrentAccountState(String accountId);

    /**
     * Возвращает сессию пользователя по её идентификатору.
     *
     * @param userTgId уникальный идентификатор пользователя в телеграм (не null)
     * @return объект с сессией пользователя, если она существует;
     * @throws NotFoundException если сессия пользователя не найдена
     */
    AccountSessionDto get(Long userTgId) throws NotFoundException;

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
     * Поменять пользователю состояние
     *
     * @param accountId id пользователя
     * @param transition переход
     */
    void moveState(Transition transition, String accountId);

    /**
     * Создать сессию, если её нет
     *
     * @param userTgId id пользователя в телеграмм
     */
    void createSessionIfNotExist(String userTgId);

    /**
     * Отчистить сессию при возврате в состояние Start
     *
     * @param userTgId id пользователя в телеграмм
     */
    void cleanSessionIfStart(String userTgId);

    /**
     * Удаляет сессию пользователя из хранилища.
     *
     * @param userTgId уникальный идентификатор пользователя в tg, чью сессию нужно удалить (не null)
     */
    void clear(Long userTgId);
}
