package com.ovidius.tradebotjava.service;

import com.ovidius.tradebotjava.domain.model.Trade;
import com.ovidius.tradebotjava.repository.TradeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TradeService {

    private final TradeRepository tradeRepository;
    private final UserProfileRepository userProfileRepository;

    public void showOpenTrades(long chatId) {
        UserProfile user = userProfileRepository.findByChatId(chatId).orElse(null);
        if (user != null) {
            return;
        }
        List<Trade> openTrades = tradeRepository.findByUserAndStatus(user, TradeStatus.OPEN);
    }

}
