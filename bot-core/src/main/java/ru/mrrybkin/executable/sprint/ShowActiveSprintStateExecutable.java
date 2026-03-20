package ru.mrrybkin.executable.sprint;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.NotFoundException;
import ru.mrrybkin.executable.BotStateExecutable;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.handler.state.sprint.ShowActiveSprintStateHandler;
import ru.mrrybkin.service.AccountService;
import ru.mrrybkin.service.SprintService;
import ru.mrrybkin.session.AccountSessionService;
import ru.mrrybkin.ui.AbstractKeyboardDtoGenerator;

/** Исполнитель для хендлера {@link ShowActiveSprintStateHandler} */
@Service
public class ShowActiveSprintStateExecutable implements BotStateExecutable {

    private final SprintService sprintService;
    private final AccountService accountService;
    private final AbstractKeyboardDtoGenerator keyboardDtoGenerator;
    private final AccountSessionService accountSessionService;

    public ShowActiveSprintStateExecutable(
            SprintService sprintService,
            AccountService accountService,
            @Qualifier("activeSprintKeyboardDtoGenerator") AbstractKeyboardDtoGenerator keyboardDtoGenerator,
            AccountSessionService accountSessionService) {
        this.sprintService = sprintService;
        this.accountService = accountService;
        this.keyboardDtoGenerator = keyboardDtoGenerator;
        this.accountSessionService = accountSessionService;
    }

    @Override
    public StateResult onEnter(String tgId) {
        var sessionDto = accountSessionService.get(Long.valueOf(tgId));

        SprintDto sprintDto;
        if (sessionDto.getSprintDto() != null) {
            sprintDto = sessionDto.getSprintDto();
        } else {
            sprintDto = getSprintFromDB(tgId);
        }

        sessionDto.setSprintDto(sprintDto);
        accountSessionService.save(sessionDto);
        return StateResult.replyWithKeyboard(
                sprintDto.toString(), keyboardDtoGenerator.generateKeyboardDto());
    }

    private SprintDto getSprintFromDB(String tgId) {
        var accountEntity =
                accountService
                        .findAccountByTgId(Long.valueOf(tgId))
                        .orElseThrow(
                                () ->
                                        new NotFoundException(
                                                "Не найден аккаунт пользователя по tgId:" + tgId,
                                                ErrorKey.ERROR_NOT_FOUND_ACTIVE_SPRINT));
        var sprintDto =
                sprintService
                        .readActiveSprint(accountEntity.getId())
                        .orElseThrow(
                                () ->
                                        new NotFoundException(
                                                "У пользователя нет активных спринтов",
                                                ErrorKey.ERROR_NOT_FOUND_ACTIVE_SPRINT));
        sprintDto.setTgId(accountEntity.getTgId());
        return sprintDto;
    }
}
