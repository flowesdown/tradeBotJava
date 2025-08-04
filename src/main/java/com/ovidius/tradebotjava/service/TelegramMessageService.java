package com.ovidius.tradebotjava.service;

import com.ovidius.tradebotjava.adapter.in.telegram.TelegramBotAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class TelegramMessageService {

    private final TelegramBotAdapter botAdapter;

    public TelegramMessageService(@Lazy TelegramBotAdapter botAdapter) {
        this.botAdapter = botAdapter;
    }

    public void sendMessage(long chatId, String text) { // <-- Исправлен тип на long
        SendMessage message = new SendMessage(String.valueOf(chatId), text);
        try {
            botAdapter.execute(message);
        } catch (TelegramApiException e) {
            log.error("Failed to send message to chat_id: {}", chatId, e);
        }
    }

    public void sendMainMenu(long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText("Главное меню:");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder()
                .text("💰 Баланс демо-счета")
                .callbackData("GET_BALANCE").build());
        row1.add(InlineKeyboardButton.builder()
                .text("📊 Активные сделки")
                .callbackData("LIST_TRADES").build());

        rows.add(row1);
        markup.setKeyboard(rows);
        message.setReplyMarkup(markup);

        try {
            botAdapter.execute(message);
        } catch (TelegramApiException e) {
            log.error("Failed to send main menu to chat_id: {}", chatId, e);
        }
    }
}