package ru.mrrybkin.executable.sprint;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.exception.InvalidDateRangeException;
import ru.mrrybkin.exception.ParseDateException;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.handler.state.sprint.CreateSprintStateHandler;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;

/** Сервис для {@link CreateSprintStateHandler} */
@Service
@RequiredArgsConstructor
public class CreateSprintStateExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final MessageService messageService;

    private static final String DATE_FORMAT_PATTERN = "dd.MM.yyyy";
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern(DATE_FORMAT_PATTERN);

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));
        sessionDto.setSprintDto(SprintDto.builder().tgId(Long.valueOf(tgId)).build());
        accountSessionService.save(sessionDto);
        return StateResult.reply(messageService.getMessage(MessageKey.SPRINT_DATE_START));
    }

    @Override
    @LogMethodAround
    public StateResult execute(String text, String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));
        var sprintDto = sessionDto.getSprintDto();

        try {
            if (sprintDto.getStartDate() == null) {
                sprintDto.setStartDate(parseDate(text));
                accountSessionService.save(sessionDto);
                return StateResult.reply(messageService.getMessage(MessageKey.SPRINT_DATE_END));
            }
            if (sprintDto.getEndDate() == null) {
                var endDate = parseDate(text);
                validateDateRange(sprintDto.getStartDate(), endDate);
                sprintDto.setEndDate(endDate);
                accountSessionService.save(sessionDto);
            }
        } catch (InvalidDateRangeException e) {
            sprintDto.setStartDate(null);
            sprintDto.setEndDate(null);
            accountSessionService.save(sessionDto);
            throw e;
        } catch (DateTimeParseException e) {
            throw new ParseDateException(
                    "Ошибка преобразования даты", ErrorKey.ERROR_PARSE_DATE, DATE_FORMAT_PATTERN);
        }

        return StateResult.transition(new Transition(State.CREATE_SPRINT, State.CREATE_GOAL_SPRINT));
    }

    private LocalDate parseDate(String text) {
        var newText = text.replace(",", ".");
        return LocalDate.parse(newText, DATE_FORMAT);
    }

    private void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (!endDate.isAfter(startDate)) {
            throw new InvalidDateRangeException(
                    "Дата окончания не может быть раньше даты начала",
                    ErrorKey.ERROR_INVALID_DATE_RANGE,
                    startDate.format(DATE_FORMAT),
                    endDate.format(DATE_FORMAT));
        }
    }
}
