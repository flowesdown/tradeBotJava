package com.ovidius.tradebotjava;


import com.ovidius.tradebotjava.adapter.in.telegram.TelegramBotAdapter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Slf4j
@SpringBootApplication
public class TradeBotJavaApplication {

    public static void main(String[] args) {
        SpringApplication.run(TradeBotJavaApplication.class, args);
    }

    @Bean
    public TelegramBotsApi telegramBotApi(TelegramBotAdapter bot) {
        try {
            log.info("--- EXECUTING BOT REGISTRATION ---");
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);
            log.info(">>> BOT '{}' SUCCESSFULLY REGISTERED! <<<", bot.getBotUsername());
            return botsApi;
        } catch (TelegramApiException e) {
            log.error("!!!!!! FAILED TO REGISTER BOT !!!!!!", e);
            throw new RuntimeException("Failed to register Telegram bot", e);
        }
    }
}
