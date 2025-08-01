package com.ovidius.tradebotjava.adapter.in.telegram;

import lombok.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class TelegramBotAdapter extends TelegramLongPollingBot{
    private final String botUsername;
    private final TelegramUpdateProcessor updateProcessor;

    public TelegramBotAdapter(@Value("${telegram.bot.token}") String botToken,
                              @Value("${telegram.bot.username}") String botUsername,
                              TelegramUpdateProcessor updateProccessor){
        super(botToken);
        this.botUsername = botUsername;
        this.updateProcessor=updateProccessor;
    }

    @Override
    public void onUpdateReceived(Update update){
        updateProcessor.processUpdate(update);
    }

    @Override
    public String getBotUsername(){
        return botUsername;
    }

}