package ru.mrrybkin.executable;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mrrybkin.aspect.LogMethodAround;
import ru.mrrybkin.engine.Transition;
import ru.mrrybkin.enums.State;
import ru.mrrybkin.enums.key.ErrorKey;
import ru.mrrybkin.exception.TechnicalRuntimeException;
import ru.mrrybkin.handler.StateResult;
import ru.mrrybkin.service.SprintService;
import ru.mrrybkin.session.AccountSessionService;

/** Исполнитель для хендлера {@link ru.mrrybkin.handler.state.SaveSessionStateHandler} */
@Service
@RequiredArgsConstructor
public class SaveSessionStateExecutable implements BotStateExecutable {

    private final AccountSessionService accountSessionService;
    private final SprintService sprintService;

    @Override
    @LogMethodAround
    public StateResult onEnter(String tgId) {
        var sessionDto = accountSessionService.get(Long.parseLong(tgId));
        var sprintDto = sessionDto.getSprintDto();
        if (sprintDto != null) {
            if (sprintService.existSprint(sprintDto.getId())) {
                sprintService.updateSprint(sprintDto);
            } else {
                sprintService.createSprint(sprintDto);
            }
            sessionDto.setSprintDto(null);
            accountSessionService.save(sessionDto);
            return StateResult.transition(new Transition(State.SAVE_SESSION, State.START));
        }
        throw new TechnicalRuntimeException("Ошибка сохранение спринта", ErrorKey.ERROR_UNIVERSAL);
    }
}
