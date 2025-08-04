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
    public void showOpenTrades(long chatId) {
        Optional<UserProfile> userProfileOpt = userProfileRepository.findByChatId(chatId);

        if (userProfileOpt.isEmpty()) {
            log.warn("Couldn't find user profile for chat_id {}", chatId);
            messageService.sendMessage(chatId,"Failed to find user profile. Pls enter /start");
            return;
        }

        UserProfile user = userProfileOpt.get();
        List<Trade> openTrades = tradeRepository.findByUserAndStatus(user, TradeStatus.OPEN);

        if(openTrades.isEmpty()) {
            messageService.sendMessage(chatId, "You have not open trades yet.");
        }else{
            StringBuilder messageText = new StringBuilder("Your open trades: \n\n");
            for(Trade openTrade : openTrades) {
                messageText.append(String.format("Open %s\n", openTrade.getAsset()));
                messageText.append(String.format("  Enter price: %.4f\n\n", openTrade.getEntryPrice()));
            }
            messageService.sendMessage(chatId, messageText.toString());
        }
    }
}