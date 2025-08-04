package com.ovidius.tradebotjava.repository;

import com.ovidius.tradebotjava.domain.model.Trade;
import com.ovidius.tradebotjava.domain.model.TradeStatus;
import com.ovidius.tradebotjava.domain.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TradeRepository extends JpaRepository<Trade, Long> {
    List<Trade> findByUserAndStatus(UserProfile user, TradeStatus status);
}
