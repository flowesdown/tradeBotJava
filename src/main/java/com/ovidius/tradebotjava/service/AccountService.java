package com.ovidius.tradebotjava.service;


import com.ovidius.tradebotjava.adapter.out.exchange.bingx.BingXApiAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserProfileRepository userProfileRepository;
    private final BingXApiAdapter bingXApiAdapter;
    private final TelegramMessageService messageService;

    public void registerUser(long chatId){
        if(userProfileRepository.findByChatId(chatId).isEmpty()){
            UserProfile profile = new UserProfile();
            profile.setChatId(chatId);
            //...
            userProfileRepository.save(profile);
            messageService.sendMessage(chatId,"You were succesfully registrated. U're welcome");
            messageService.sendMainMenu(chatId);
        }else{
            messageService.sendMessage(chatId, "You have been registated yet");
        }
    }

    public void sendBalance(long chatId){
        BigDecimal balance = bingXApiAdapter.getDemoAccountBalance();
        messageService.sendMessage(chatId,"Ur demo-balance: "+ balance+" USDT");
    }

}
