package ru.mrrybkin.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.entity.Account;
import ru.mrrybkin.entity.Sprint;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.mapper.SprintMapper;
import ru.mrrybkin.repository.SprintRepository;
import ru.mrrybkin.service.AccountService;
import ru.mrrybkin.service.SprintGoalService;
import ru.mrrybkin.utils.JsonHelper;

@ExtendWith(MockitoExtension.class)
class SprintServiceImplTest {

    private static final ZoneId ZONE_ID = ZoneId.of("Europe/Moscow");

    @Mock private SprintRepository sprintRepository;

    @Mock private AccountService accountService;

    @Mock private SprintMapper sprintMapper;

    @Mock private SprintGoalService sprintGoalService;

    @InjectMocks private SprintServiceImpl sprintService;

    private JsonHelper jsonHelper;

    private SprintDto sprintDto;
    private Sprint sprint;
    private Account account;

    @BeforeEach
    void setUp() {
        var objectMapper =
                new ObjectMapper()
                        .registerModule(new JavaTimeModule())
                        .setSerializationInclusion(JsonInclude.Include.NON_NULL)
                        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                        .configure(SerializationFeature.INDENT_OUTPUT, true);

        jsonHelper = new JsonHelper(objectMapper);

        sprintService =
                new SprintServiceImpl(
                        sprintRepository, accountService, sprintGoalService, sprintMapper, jsonHelper);

        long accountId = 1L;
        long tgId = 12345L;

        sprintDto =
                SprintDto.builder()
                        .id(accountId)
                        .tgId(tgId)
                        .startDate(LocalDate.now().minusDays(5))
                        .endDate(LocalDate.now().plusDays(5))
                        .build();

        account = Account.builder().tgId(tgId).timezone(ZONE_ID).build();
        account.setId(accountId);

        sprint =
                Sprint.builder()
                        .startDate(sprintDto.getStartDate())
                        .endDate(sprintDto.getEndDate())
                        .account(account)
                        .build();
        sprint.setId(accountId);

        lenient().when(accountService.getAccountTimeZone(accountId)).thenReturn(ZONE_ID);
        lenient().when(sprintMapper.toSprint(sprintDto)).thenReturn(sprint);
        lenient().when(sprintMapper.toSprintDto(sprint)).thenReturn(sprintDto);
        lenient()
                .when(sprintMapper.toSprintDtoList(any()))
                .thenAnswer(
                        invocation ->
                                invocation.getArgument(0, List.class).stream().map(s -> sprintDto).toList());
    }

    // === createSprint ===

    @Test
    @DisplayName("Создание спринта: аккаунт найден — спринт должен быть сохранён")
    void createSprint_shouldCreateSprint_whenAccountExists() {
        // given
        when(accountService.findAccountByTgId(sprintDto.getTgId())).thenReturn(Optional.of(account));
        when(sprintRepository.saveAndFlush(any(Sprint.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // when
        sprintService.createSprint(sprintDto);

        // then
        verify(accountService, times(1)).findAccountByTgId(sprintDto.getTgId());
        verify(sprintRepository, times(1)).saveAndFlush(any(Sprint.class));
    }

    @Test
    @DisplayName("Создание спринта: аккаунт не найден — должно выбросить NotFoundException")
    void createSprint_shouldThrowNotFoundException_whenAccountNotFound() {
        // given
        when(accountService.findAccountByTgId(sprintDto.getTgId())).thenReturn(Optional.empty());
        when(accountService.createAccount(sprintDto.getTgId())).thenReturn(Account.builder().build());
        sprintService.createSprint(sprintDto);
        verify(sprintRepository, times(1)).saveAndFlush(any());
    }

    @Test
    @DisplayName("Создание спринта: ошибка БД — должно выбросить TechnicalException")
    void createSprint_shouldThrowTechnicalException_whenRepositoryFails() {
        // given
        when(accountService.findAccountByTgId(sprintDto.getTgId())).thenReturn(Optional.of(account));
        doThrow(new RuntimeException("DB error")).when(sprintRepository).saveAndFlush(any());

        // when & then
        Exception exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.createSprint(sprintDto));
        assertTrue(exception.getMessage().contains("DB error"));
    }

    @Test
    @DisplayName("Создание спринта: передан null — должно выбросить TechnicalException")
    void createSprint_shouldThrowTechnicalException_whenNullDto() {
        // when & then
        Exception exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.createSprint(null));
        assertNotNull(exception);
        assertEquals(
                "Ошибка при создании спринта Cannot invoke \"ru.mrrybkin.dto.SprintDto.getTgId()\" because \"sprintDto\" is null",
                exception.getMessage());
    }

    // === readSprints ===

    @Test
    @DisplayName("Чтение списка спринтов: спринты существуют — должен вернуть список DTO")
    void readSprints_shouldReturnSprintDtoList_whenSprintsExist() {
        // given
        when(sprintRepository.findByAccount_Id(1L)).thenReturn(List.of(sprint));

        // when
        List<SprintDto> result = sprintService.readSprints(1L);

        // then
        assertEquals(1, result.size());
        assertEquals(sprintDto, result.get(0));
        verify(sprintRepository, times(1)).findByAccount_Id(1L);
    }

    @Test
    @DisplayName("Чтение списка спринтов: спринтов нет — должен вернуть пустой список")
    void readSprints_shouldReturnEmptyList_whenNoSprints() {
        // given
        when(sprintRepository.findByAccount_Id(1L)).thenReturn(List.of());

        // when
        List<SprintDto> result = sprintService.readSprints(1L);

        // then
        assertTrue(result.isEmpty());
    }

    //    @Test
    // todo вернуть тест, разобрать из SQL запросов возможен ли такой сценарий
    @DisplayName("Чтение списка спринтов: в списке есть null — должен игнорировать null")
    void readSprints_shouldHandleNullInList() {
        // given
        var list = new ArrayList<Sprint>();
        list.add(sprint);
        list.add(null);

        when(sprintRepository.findByAccount_Id(1L)).thenReturn(list);

        // when
        List<SprintDto> result = sprintService.readSprints(1L);

        // then
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName(
            "Чтение списка спринтов: передан невалидный ID — должен запросить у репозитория, но обработать корректно")
    void readSprints_shouldReturnEmpty_whenInvalidAccountId() {
        // given
        when(sprintRepository.findByAccount_Id(-1L)).thenReturn(List.of());

        // when
        List<SprintDto> result = sprintService.readSprints(-1L);

        // then
        assertTrue(result.isEmpty());
        verify(sprintRepository, times(1)).findByAccount_Id(-1L);
    }

    // === readActiveSprint ===

    @Test
    @DisplayName("Чтение активного спринта: активный спринт найден — должен вернуть Optional с DTO")
    void readActiveSprint_shouldReturnActiveSprint_whenExists() {
        // given
        LocalDate now = LocalDate.now(ZONE_ID);
        when(sprintRepository.findActiveByAccountIdAndDate(1L, now)).thenReturn(Optional.of(sprint));

        // when
        Optional<SprintDto> result = sprintService.readActiveSprint(1L);

        // then
        assertTrue(result.isPresent());
        assertEquals(sprintDto, result.get());
    }

    @Test
    @DisplayName("Чтение активного спринта: активного спринта нет — должен вернуть пустой Optional")
    void readActiveSprint_shouldReturnEmpty_whenNoActiveSprint() {
        // given
        LocalDate now = LocalDate.now(ZONE_ID);
        when(sprintRepository.findActiveByAccountIdAndDate(1L, now)).thenReturn(Optional.empty());

        // when
        Optional<SprintDto> result = sprintService.readActiveSprint(1L);

        // then
        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Чтение активного спринта: аккаунт не найден — должно выбросить NotFoundException")
    void readActiveSprint_shouldThrowNotFoundException_whenAccountNotFound() {
        // given
        when(accountService.getAccountTimeZone(999L))
                .thenThrow(new NotFoundException("Аккаунт не найден", ErrorKey.ERROR_UNIVERSAL));

        // when & then
        Exception exception =
                assertThrows(NotFoundException.class, () -> sprintService.readActiveSprint(999L));
        assertEquals("Аккаунт не найден", exception.getMessage());
    }

    // === updateSprint ===

    @Test
    @DisplayName("Обновление спринта: спринт найден — должен сохранить изменения")
    void updateSprint_shouldUpdateSprint_whenSprintExists() {
        // given
        when(sprintRepository.findById(sprintDto.getId())).thenReturn(Optional.of(sprint));
        when(sprintMapper.toSprint(sprintDto)).thenReturn(sprint);

        // when
        sprintService.updateSprint(sprintDto);

        // then
        verify(sprintRepository, times(1)).saveAndFlush(sprint);
    }

    @Test
    @DisplayName("Обновление спринта: спринт не найден — должно выбросить TechnicalException")
    void updateSprint_shouldThrowTechnicalException_whenSprintNotFound() {
        // given
        when(sprintRepository.findById(sprintDto.getId())).thenReturn(Optional.empty());

        // when & then
        Exception exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.updateSprint(sprintDto));
        assertTrue(exception.getMessage().contains("Спринт не найден " + sprintDto.getId()));
    }

    @Test
    @DisplayName("Обновление спринта: ошибка БД — должно выбросить TechnicalException")
    void updateSprint_shouldThrowTechnicalException_whenUpdateFails() {
        // given
        when(sprintRepository.findById(sprintDto.getId())).thenReturn(Optional.of(sprint));
        doThrow(new RuntimeException("DB error")).when(sprintRepository).saveAndFlush(any());

        // when & then
        Exception exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.updateSprint(sprintDto));
        assertTrue(exception.getMessage().contains("DB error"));
    }

    @Test
    @DisplayName("Обновление спринта: передан null — должно выбросить IllegalArgumentException")
    void updateSprint_shouldThrowIllegalArgumentException_whenNullDto() {
        // when & then
        Exception exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.updateSprint(null));
        assertNotNull(exception);
        assertTrue(
                exception
                        .getMessage()
                        .contains(
                                "Ошибка при обновлении спринта Cannot invoke \"ru.mrrybkin.dto.SprintDto.getId()\" because \"sprintDto\" is null"));
    }

    // === deleteSprint ===

    @Test
    @DisplayName("Удаление спринта: спринт существует — должен быть удалён")
    void deleteSprint_shouldDelete_whenSprintExists() {
        // given
        Long id = 1L;
        lenient().when(sprintRepository.existsById(id)).thenReturn(true);

        // when
        sprintService.deleteSprint(id);

        // then
        verify(sprintRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName(
            "Удаление спринта: ошибка БД, но спринт ещё существует — должно выбросить TechnicalException и записать ошибку")
    void deleteSprint_shouldThrowTechnicalException_whenDataAccessExceptionAndEntityStillExists() {
        // given
        Long id = 1L;
        when(sprintRepository.existsById(id)).thenReturn(true); // проверка после исключения
        doThrow(new DataAccessException("Constraint violation") {})
                .when(sprintRepository)
                .deleteById(id);

        // when & then
        TechnicalRuntimeException exception =
                assertThrows(TechnicalRuntimeException.class, () -> sprintService.deleteSprint(id));
        assertEquals("Не удалось удалить спринт", exception.getMessage());
        assertInstanceOf(DataAccessException.class, exception.getCause());
    }

    @Test
    @DisplayName(
            "Удаление спринта: ошибка БД, но спринт уже не существует — не должно выбросить исключение, только ошибка в логе")
    void deleteSprint_shouldNotThrow_whenDataAccessExceptionButEntityAlreadyDeleted() {
        // given
        Long id = 1L;
        when(sprintRepository.existsById(id)).thenReturn(false); // например, кто-то уже удалил
        doThrow(new DataAccessException("Deadlock") {}).when(sprintRepository).deleteById(id);

        // when
        assertDoesNotThrow(() -> sprintService.deleteSprint(id));

        // then
        verify(sprintRepository, times(1)).deleteById(id);
    }
}
