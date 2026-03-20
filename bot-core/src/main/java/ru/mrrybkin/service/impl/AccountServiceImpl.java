package ru.mrrybkin.service.impl;

import java.time.ZoneId;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.AccountDto;
import ru.mrrybkin.entity.Account;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.repository.AccountRepository;
import ru.mrrybkin.service.AccountService;

/** impl of {@link AccountService} */
@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    @LogMethodAround
    public Account createAccount(Long tgId) {
        var accountOpt = accountRepository.findByTgId(tgId);

        if (accountOpt.isPresent()) {
            log.info("Аккаунт с id {} уже существует", tgId);
            return accountOpt.get();
        }

        var account = Account.builder().tgId(tgId).build();
        return accountRepository.saveAndFlush(account);
    }

    @Override
    @LogMethodAround
    public Optional<AccountDto> findByTgId(Long tgId) {
        var optAccount = accountRepository.findByTgId(tgId);

        if (optAccount.isEmpty()) {
            log.info("Аккаунт с id {} НЕ найден", tgId);
            return Optional.empty();
        }

        log.info("Аккаунт с id {} найден", tgId);

        var account = optAccount.get();
        var accountDto =
                AccountDto.builder()
                        .id(account.getId())
                        .tgId(account.getTgId())
                        .username(account.getUsername())
                        .build();

        return Optional.of(accountDto);
    }

    @Override
    @LogMethodAround
    public Optional<Account> findAccountByTgId(Long tgId) {
        var optAccount = accountRepository.findByTgId(tgId);

        log.info("По id {} найден аккаунт: {}", tgId, optAccount);

        return optAccount;
    }

    @Override
    @LogMethodAround
    public List<AccountDto> findAll() {
        var accountList = accountRepository.findAll();

        var accountDtoList =
                accountList.stream()
                        .filter(Objects::nonNull)
                        .map(
                                account ->
                                        AccountDto.builder()
                                                .id(account.getId())
                                                .tgId(account.getTgId())
                                                .username(account.getUsername())
                                                .build())
                        .toList();

        log.info("Список аккаунтов: {}", accountDtoList);

        return accountDtoList;
    }

    @Override
    @LogMethodAround
    // todo доработать метод на примере deleteSprint
    public void deleteAccount(Long tgId) {
        boolean isExistsAccount = accountRepository.existsByTgId(tgId);

        if (!isExistsAccount) {
            log.info("Аккаунт с id {} НЕ найден", tgId);
            return;
        }

        accountRepository.deleteByTgId(tgId);
        log.info("Аккаунт с id {} успешно удален", tgId);
    }

    @Override
    @LogMethodAround
    public ZoneId getAccountTimeZone(Long id) {
        var optAccount = accountRepository.findById(id);

        if (optAccount.isEmpty()) {
            throw new NotFoundException("Не найден аккаунт с id " + id, ErrorKey.ERROR_UNIVERSAL);
        }

        var timeZone = optAccount.get().getTimezone();
        if (timeZone == null) {
            timeZone = ZoneId.systemDefault();
        }
        log.info("Аккаунт id = {}, timezone = {}", id, timeZone);
        return timeZone;
    }
}
