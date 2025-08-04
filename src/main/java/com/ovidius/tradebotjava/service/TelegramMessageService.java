package com.ovidius.tradebotjava.service;

import com.ovidius.tradebotjava.adapter.in.telegram.TelegramBotAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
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
        SendMessage message = new SendMessage(String.valueOf(chatId), "Главное меню:");
        message.setReplyMarkup(getMainMenuKeyboard());
        try {
            botAdapter.execute(message);
        } catch (TelegramApiException e) {
            log.error("Failed to send main menu to chat_id: {}", chatId, e);
        }
    }
    public void editMessage(long chatId,int messageId, String newText) {
        EditMessageText message = new EditMessageText();
        message.setChatId(chatId);
        message.setMessageId(messageId);
        message.setText(newText);
        message.setReplyMarkup(getMainMenuKeyboard());
        try {
            botAdapter.execute(message);
        }catch (TelegramApiException e){
            log.error("Failed to send message to chat_id: {}", chatId, e);
            if (!e.getMessage().contains("message is not modified")) {
                log.error("Failed to edit message with id {} in chat {}", messageId, chatId, e);
            }
        }
    }

    private InlineKeyboardMarkup getMainMenuKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> row1 = new ArrayList<>();

        row1.add(InlineKeyboardButton.builder()
                .text("Balance demo-account")
                .callbackData("GET_BALANCE").build());
        row1.add(InlineKeyboardButton.builder()
                .text("Active trades")
                .callbackData("LIST_TRADES").build());
        rows.add(row1);
        markup.setKeyboard(rows);
        return markup;
    }
}