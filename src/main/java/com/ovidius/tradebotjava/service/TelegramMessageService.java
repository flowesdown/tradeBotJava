package com.ovidius.tradebotjava.service;


import com.ovidius.tradebotjava.adapter.in.telegram.TelegramBotAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class TelegramMessageService {

    private final TelegramBotAdapter botAdapter;

    public void sendMessage(String chatId, String text) {
        SendMessage message = new SendMessage(String.valueOf(chatId), text);
        try{
            botAdapter.execute(message);
        }catch (TelegramApiException e){
            log.error("Failed to send msg" , e);
        }
    }

    public void sendMainMenu (long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText("Main Menu");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder().
                text("Ur balance demo-account").
                callbackData("GET_BALANCE").build());
        row1.add(InlineKeyboardButton.builder().
                text("Active geshefts").
                callbackData("LIST_TRADES").build());

        rows.add(row1);
        markup.setKeyboard(rows);
        message.setReplyMarkup(markup);

        //...
    }
}
