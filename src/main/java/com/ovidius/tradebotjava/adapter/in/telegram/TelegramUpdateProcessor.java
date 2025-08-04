package com.ovidius.tradebotjava.adapter.in.telegram;


import com.ovidius.tradebotjava.service.AccountService;
import com.ovidius.tradebotjava.service.TradingService;
import lombok.RequiredArgsConstructor;


import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Component
@RequiredArgsConstructor
public class TelegramUpdateProcessor {

    private final AccountService accountService;
    private final TradingService tradingService;

    public void processUpdate(final Update update) {
        if(update.hasMessage() && update.getMessage().hasText()) {
            String text = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            switch(text){
                case "/start":
                    accountService.registerUser(chatId);
                    break;
                case "/balance":
                    accountService.sendBalance(chatId);
                    break;
                //.....
                default:
                    log.warn("Received unknown update {}", text);
                    break;
            }
        } else if(update.hasCallbackQuery()){
        String callbackData = update.getCallbackQuery().getData();
        long chatId = update.getCallbackQuery().getMessage().getChatId();

        switch(callbackData){
            case "GET_BALANCE":
                accountService.sendBalance(chatId);
                break;
            case "LIST_TRADES":
                tradingService.showOpenTrades(chatId);
                break;
            default:
                if(callbackData.startsWith("BUY_")){
                    tradingService.handleBuyCallback(chatId, callbackData);
                }else{
                    log.warn("Received unknown update {}", callbackData);
                }
                break;
        }

        if(callbackData.startsWith("BUY_")){
            tradingService.handleBuyCallback(chatId, callbackData);
        }
    }
    }

}
