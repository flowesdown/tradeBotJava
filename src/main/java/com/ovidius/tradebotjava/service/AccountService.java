package com.ovidius.tradebotjava.service;

import com.ovidius.tradebotjava.adapter.out.exchange.bingx.BingXApiAdapter;
import com.ovidius.tradebotjava.domain.model.UserProfile;
import com.ovidius.tradebotjava.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserProfileRepository userProfileRepository;
    private final BingXApiAdapter bingXApiAdapter;
    private final TelegramMessageService messageService;

    @Transactional
    public void registerUser(long chatId) {
        Optional<UserProfile> userOpt = userProfileRepository.findByChatId(chatId);

        userOpt.ifPresentOrElse(
                (user) -> {
                    log.info("User with chat_id: {} is already registered.", chatId);
                    messageService.sendMessage(chatId, "Вы уже были зарегистрированы.");
                    messageService.sendMainMenu(chatId);
                },
                () -> {
                    log.info("Registering new user with chat_id: {}", chatId);
                    UserProfile newUser = new UserProfile();
                    newUser.setChatId(chatId);
                    userProfileRepository.save(newUser);

                    messageService.sendMessage(chatId, "Вы успешно зарегистрированы. Добро пожаловать!");
                    messageService.sendMainMenu(chatId);
                }
        );
    }

    public void sendBalance(long chatId,int messageId) {
        BigDecimal balance = bingXApiAdapter.getDemoAccountBalance();
        String messageText = String.format("Ваш демо-баланс: %.2f USDT", balance);
        messageService.editMessage(chatId, messageId, messageText);    }
    public void sendNewBalanceMessage(long chatId) {
        BigDecimal balance = bingXApiAdapter.getDemoAccountBalance();
        String messageText = String.format("Your demo-account: %.2f USDT", balance);
        messageService.sendMessage(chatId,messageText);
    }
}