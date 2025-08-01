package com.ovidius.tradebotjava.domain.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Trade {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private UserProfile user;

    @Enumerated(EnumType.STRING)
    private Asset asset;//sol, ton, eth

    @Enumerated(EnumType.STRING)
    private TradeStatus status;

    private BigDecimal entryPrice;
    private BigDecimal closePrice;
    private BigDecimal amount;
    private LocalDateTime openTimestamp;
    private LocalDateTime closeTimestamp;
}
