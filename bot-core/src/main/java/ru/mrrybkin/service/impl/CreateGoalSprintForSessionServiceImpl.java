package ru.mrrybkin.service.impl;

import jakarta.annotation.Nullable;
import java.math.BigDecimal;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.enums.key.MessageKey;
import ru.mrrybkin.exception.ParseNumberException;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.CreateGoalForSessionService;
import ru.mrrybkin.service.MessageService;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.session.data.AccountSessionDto;

/** Сервис для создания цели спринта */
@Service
@RequiredArgsConstructor
public class CreateGoalSprintForSessionServiceImpl implements CreateGoalForSessionService {

    private final MessageService messageService;
    private final AccountSessionService accountSessionService;

    @Override
    public Optional<StateResult> setDescription(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey) {
        var sprintGoalDto = sessionDto.getSprintGoal();
        if (sprintGoalDto.getDescription() == null) {
            sprintGoalDto.setDescription(text);
            return saveSprintGoal(sessionDto, messageKey);
        }
        return Optional.empty();
    }

    @Override
    public Optional<StateResult> setUnit(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey) {
        var sprintGoalDto = sessionDto.getSprintGoal();
        if (sprintGoalDto.getUnit() == null) {
            sprintGoalDto.setUnit(text);
            return saveSprintGoal(sessionDto, messageKey);
        }
        return Optional.empty();
    }

    @Override
    public Optional<StateResult> setRequiredSteps(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey) {
        var sprintGoalDto = sessionDto.getSprintGoal();
        try {
            if (sprintGoalDto.getRequiredSteps() == null) {
                var number = new BigDecimal(text);

                if (number.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new NumberFormatException("Введенное количество должно быть больше 0");
                }

                sprintGoalDto.setRequiredSteps(new BigDecimal(text));
                return saveSprintGoal(sessionDto, messageKey);
            }
        } catch (NumberFormatException e) {
            throw new ParseNumberException(
                    "Ошибка преобразования общего количества шагов для цели", ErrorKey.ERROR_PARSE_NUMBER);
        }
        return Optional.empty();
    }

    @Override
    public Optional<StateResult> setCompletedSteps(
            String text, AccountSessionDto sessionDto, @Nullable MessageKey messageKey) {
        var sprintGoalDto = sessionDto.getSprintGoal();
        try {
            if (sprintGoalDto.getCompletedSteps() == null) {
                sprintGoalDto.setCompletedSteps(new BigDecimal(text));
                return saveSprintGoal(sessionDto, messageKey);
            }
        } catch (NumberFormatException e) {
            throw new ParseNumberException(
                    "Ошибка преобразования завершённого количества шагов для цели",
                    ErrorKey.ERROR_PARSE_NUMBER);
        }
        return Optional.empty();
    }

    private Optional<StateResult> saveSprintGoal(
            AccountSessionDto sessionDto, @Nullable MessageKey messageKey) {
        accountSessionService.save(sessionDto);
        return messageKey != null
                ? Optional.of(StateResult.reply(messageService.getMessage(messageKey)))
                : Optional.empty();
    }
}
