package com.ovidius.tradebotjava.repository;

import com.ovidius.tradebotjava.domain.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByChatId(Long chatId);
}
