package com.ovidius.tradebotjava;

import com.ovidius.tradebotjava.adapter.TelegramBotAdapter; // Убедитесь, что импорт правильный
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@SpringBootApplication
public class TradeBotJavaApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(TradeBotJavaApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(TradeBotJavaApplication.class, args);
    }

    @Bean
    public TelegramBotsApi telegramBotsApi(TelegramBotAdapter bot) {
        try {
            LOGGER.info("!!! EXECUTING BOT REGISTRATION FROM MAIN CLASS !!!");

            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);

            LOGGER.info(">>> BOT '{}' SUCCESSFULLY REGISTERED! <<<", bot.getBotUsername());
            return botsApi;

        } catch (TelegramApiException e) {
            LOGGER.error("!!!!!! FAILED TO REGISTER BOT !!!!!!", e);
            throw new RuntimeException(e);
        }
    }
}