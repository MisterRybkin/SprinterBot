package ru.mrrybkin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO для передачи информации об аккаунте пользователя. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {
    /** Уникальный идентификатор аккаунта */
    private Long id;

    /** Id пользователя в Telegram */
    private Long tgId;

    /** Имя пользователя */
    private String username;
}
