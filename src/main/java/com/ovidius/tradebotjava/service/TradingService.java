package com.ovidius.tradebotjava.service;

import com.ovidius.tradebotjava.domain.model.Trade;
import com.ovidius.tradebotjava.domain.model.TradeStatus;
import com.ovidius.tradebotjava.domain.model.UserProfile;
import com.ovidius.tradebotjava.repository.TradeRepository;
import com.ovidius.tradebotjava.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TradingService {

    private final TelegramMessageService messageService;
    private final UserProfileRepository userProfileRepository;
    private final TradeRepository tradeRepository;

    public void handleBuyCallback(long chatId, String callbackData) {
        log.info("BUY callback received from chat_id {}: {}", chatId, callbackData);
        messageService.sendMessage(chatId, "Функция покупки в разработке.");
    }
    public void showOpenTrades(long chatId, int messageId) {
        Optional<UserProfile> userProfileOpt = userProfileRepository.findByChatId(chatId);

        String messageText;

        if (userProfileOpt.isEmpty()) {
            log.warn("Couldn't find user profile for chat_id {}", chatId);
            String errorMessage = "Не удалось найти ваш профиль. Пожалуйста, выполните команду /start.";
            messageService.editMessage(chatId, messageId, errorMessage);
            return;
        }

        UserProfile user = userProfileOpt.get();
        List<Trade> openTrades = tradeRepository.findByUserAndStatus(user, TradeStatus.OPEN);

        if(openTrades.isEmpty()) {
            String infoMessage = "You have no open trades.";
            messageService.editMessage(chatId, messageId, infoMessage);
            return;
        }
        StringBuilder sb = new StringBuilder("Your active trades:\n\n");
        for (Trade trade : openTrades) {
            sb.append(String.format("   Active: %s\n", trade.getAsset()));
            sb.append(String.format("   Entry Price: %.4f\n\n", trade.getEntryPrice()));
        }

        messageService.editMessage(chatId, messageId, sb.toString());
    }
}