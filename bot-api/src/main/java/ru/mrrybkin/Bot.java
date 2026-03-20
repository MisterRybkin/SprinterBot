package ru.mrrybkin;

import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.AfterBotRegistration;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.mrrybkin.api.BotApi;
import ru.mrrybkin.dto.BotRequest;
import ru.mrrybkin.dto.BotResponse;
import ru.mrrybkin.keyboard.KeyboardGenerated;

/** Основной класс бота для Telegram */
@Slf4j
@Component
public class Bot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer {

    private final String botToken;
    private final BotApi botApi;
    private final TelegramClient telegramClient;
    private final KeyboardGenerated keyboardGenerated;

    public Bot(
            BotApi botApi, @Value("${bot.token}") String botToken, KeyboardGenerated keyboardGenerated) {
        this.botToken = botToken;
        this.botApi = botApi;
        this.telegramClient = new OkHttpTelegramClient(botToken);
        this.keyboardGenerated = keyboardGenerated;
    }

    @Override
    public void consume(Update update) {
        Message message = update.getMessage();
        if (message != null && message.hasText()) {
            log.info("Получено сообщение от пользователя - {}", message.getText());

            var botRequest =
                    BotRequest.builder().text(message.getText()).userId(getUserId(message)).build();

            var result = botApi.apply(botRequest);

            try {
                sendMessage(message, result);
            } catch (TelegramApiException e) {
                log.error("Ошибка при отправке сообщения в телеграм - ", e);
            }
        } else {
            log.info("Сообщение от пользователя пустое или не содержит текста - {}", update.getMessage());
        }
    }

    private void sendMessage(Message message, BotResponse response) throws TelegramApiException {
        if (response.hasEmpty()) return;

        SendMessage sendMessage =
                new SendMessage(String.valueOf(message.getChatId()), response.getReply());

        if (response.hasKeyboard()) {
            sendMessage.setReplyMarkup(keyboardGenerated.generate(response.getKeyboard()));
        }
        telegramClient.execute(sendMessage);
    }

    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    /**
     * Метод вызывается после регистрации бота
     *
     * @param botSession сессия бота
     */
    @AfterBotRegistration
    public void afterRegistration(BotSession botSession) {
        System.out.println("Registered bot running state is: " + botSession.isRunning());
    }

    private @NonNull String getUserId(Message message) {
        return String.valueOf(message.getFrom().getId());
    }
}
