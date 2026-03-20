package ru.mrrybkin.executable.sprint;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.exception.InvalidDateRangeException;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.exception.ParseDateException;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;

/** Исполнитель для хендлера {@link ru.mrrybkin.handler.state.sprint.ChangeDateSprintHandler} */
@Service
@RequiredArgsConstructor
public class ChangeDateSprintExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final MessageService messageService;

    private static final String DATE_FORMAT_PATTERN = "dd.MM.yyyy";
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern(DATE_FORMAT_PATTERN);

    @Override
    public StateResult onEnter(String tgId) {
        var sessionDto = accountSessionService.get(Long.parseLong(tgId));
        var sprintDto = sessionDto.getSprintDto();
        if (sprintDto == null)
            throw new NotFoundException("Не найден спринт в сессии tgId - ", ErrorKey.ERROR_UNIVERSAL);
        sprintDto.setStartDate(null);
        sprintDto.setEndDate(null);
        accountSessionService.save(sessionDto);
        return StateResult.reply(messageService.getMessage(MessageKey.SPRINT_DATE_START));
    }

    @Override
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

        return StateResult.transition(
                new Transition(State.CHANGE_DATE_SPRINT, State.SHOW_ACTIVE_SPRINT));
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
