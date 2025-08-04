package com.ovidius.tradebotjava.adapter.out.exchange.bingx;

import com.ovidius.tradebotjava.domain.model.Asset;
import com.ovidius.tradebotjava.domain.model.OrderType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BingXApiAdapter {

    @Value("${bingx.api.key}")
    private String apiKey;

    @Value("${bingx.api.secret}")
    private String apiSecret;

    public BigDecimal getDemoAccountBalance() {
        //Logic
        System.out.println("request to balance...");
        return new BigDecimal("10000.0");
    }

    public void executeOrder(Asset asset, OrderType type, BigDecimal amount) {
        System.out.println("executing order: " + type + " " + amount + " " + asset);
    }

}
