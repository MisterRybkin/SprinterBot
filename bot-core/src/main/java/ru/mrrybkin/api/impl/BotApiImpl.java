package ru.mrrybkin.api.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mrrybkin.api.BotApi;
import ru.mrrybkin.dto.BotRequest;
import ru.mrrybkin.dto.BotResponse;
import ru.mrrybkin.engine.StateMachineEngine;

/** impl for {@link BotApi} */
@Component
@RequiredArgsConstructor
public class BotApiImpl implements BotApi {

    private final StateMachineEngine stateMachineEngine;

    @Override
    public BotResponse apply(BotRequest request) {
        return stateMachineEngine.run(request);
    }
}
