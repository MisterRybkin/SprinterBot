package ru.mrrybkin.session.impl;

import java.time.Duration;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import ru.mrrybkin.session.AccountSessionStorage;
import ru.mrrybkin.session.data.AccountSessionDto;

/** impl для Redis {@link AccountSessionStorage} */
@Service
@RequiredArgsConstructor
@Profile("prom")
public class RedisAccountSessionStorage implements AccountSessionStorage {

    //    private final RedisTemplate<String, UserSession> redisTemplate;

    private static final Duration TTL = Duration.ofMinutes(30);

    @Override
    public Optional<AccountSessionDto> get(Long userTgId) {
        //        return Optional.ofNullable(redisTemplate.opsForValue()
        //                .get(key(userId)));
        return Optional.empty();
    }

    @Override
    public void save(AccountSessionDto session) {
        //        redisTemplate.opsForValue()
        //                .set(key(session.userId()), session, TTL);
    }

    @Override
    public void clear(Long userTgId) {
        //        redisTemplate.delete(key(userId));
    }

    private String key(Long userId) {
        return "user:session:" + userId;
    }
}
