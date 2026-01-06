package com.cems.service;

import com.cems.model.Session;
import com.cems.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SessionManagementService {
    
    @Autowired
    private SessionRepository sessionRepository;
    
    @Scheduled(fixedRate = 3600000) // Run every hour
    @Transactional
    public void cleanupExpiredSessions() {
        sessionRepository.deleteExpiredSessions(LocalDateTime.now());
    }
    
    public boolean isValidSession(Long userId, String userType, String deviceId) {
        return sessionRepository.findByUserIdAndUserTypeAndDeviceId(userId, userType, deviceId)
                .map(session -> session.getExpiresAt().isAfter(LocalDateTime.now()))
                .orElse(false);
    }
}
