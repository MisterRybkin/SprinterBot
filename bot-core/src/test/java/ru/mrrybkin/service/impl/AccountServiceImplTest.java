package ru.mrrybkin.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.ZoneId;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mrrybkin.dto.AccountDto;
import ru.mrrybkin.entity.Account;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.repository.AccountRepository;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    private static final ZoneId ZONE_ID = ZoneId.of("Europe/Moscow");

    @InjectMocks private AccountServiceImpl accountService;

    @Mock private AccountRepository accountRepository;

    @Test
    @DisplayName("Тестируем создание уже существующего аккаунта")
    void testCreateAccount_whenAccountAlreadyExists_shouldNotCreateNewAccount() {
        // Arrange
        Long tgId = 12345L;

        when(accountRepository.findByTgId(tgId)).thenReturn(Optional.of(Account.builder().build()));

        // Act
        accountService.createAccount(tgId);

        // Assert
        verify(accountRepository, never()).saveAndFlush(any(Account.class));
    }

    @Test
    @DisplayName("Тестируем создание нового аккаунта")
    void testCreateAccount_whenAccountDoesNotExist_shouldCreateNewAccount() {
        // Arrange
        Long tgId = 12345L;
        String username = "test_user";
        Account expectedAccount = Account.builder().tgId(tgId).username(username).build();

        when(accountRepository.findByTgId(tgId)).thenReturn(Optional.empty());

        // Act
        accountService.createAccount(tgId);

        // Assert
        verify(accountRepository).saveAndFlush(expectedAccount);
    }

    @Test
    @DisplayName("Тестируем поиск аккаунта по id чата")
    void testFindByTgId_whenAccountExists_returnsAccountDto() {
        // Arrange
        long tgId = 12345;
        var account = new Account(tgId, "test_user", ZONE_ID);
        when(accountRepository.findByTgId(tgId)).thenReturn(Optional.of(account));

        // Act
        Optional<AccountDto> result = accountService.findByTgId(tgId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(tgId, result.get().getTgId());
        assertEquals("test_user", result.get().getUsername());
    }

    @Test
    @DisplayName("Тестируем поиск аккаунта по id чата, когда аккаунт не существует")
    void testFindByTgId_whenAccountDoesNotExist_returnsEmptyOptional() {
        // Arrange
        Long tgId = 67890L;
        when(accountRepository.findByTgId(tgId)).thenReturn(Optional.empty());

        // Act
        Optional<AccountDto> result = accountService.findByTgId(tgId);

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void getAccountTimeZone_shouldReturnTimeZone_whenAccountExists() {
        // given
        Long id = 1L;
        ZoneId expectedZone = ZONE_ID;

        Account account = Account.builder().tgId(12345L).timezone(expectedZone).build();
        account.setId(id);
        when(accountRepository.findById(id)).thenReturn(Optional.of(account));

        // when
        ZoneId result = accountService.getAccountTimeZone(id);

        // then
        assertEquals(expectedZone, result);
        verify(accountRepository, times(1)).findById(id);
    }

    @Test
    void getAccountTimeZone_shouldThrowNotFoundException_whenAccountDoesNotExist() {
        // given
        Long id = 999L;

        when(accountRepository.findById(id)).thenReturn(Optional.empty());

        // when & then
        assertThrows(
                NotFoundException.class,
                () -> accountService.getAccountTimeZone(id),
                "Не найден аккаунт с id 999");

        verify(accountRepository, times(1)).findById(id);
    }
}
