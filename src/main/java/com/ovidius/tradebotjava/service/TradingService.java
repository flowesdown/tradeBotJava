package com.ovidius.tradebotjava.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TradingService {

    private final TelegramMessageService messageService;

    public void handleBuyCallback(long chatId, String callbackData) {
        log.info("BUY callback received from chat_id {}: {}", chatId, callbackData);
        messageService.sendMessage(chatId, "Функция покупки в разработке.");
    }
}