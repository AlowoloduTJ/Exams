package com.cems.repository;

import com.cems.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    Optional<Session> findByUserIdAndUserTypeAndDeviceId(Long userId, String userType, String deviceId);
    
    List<Session> findByUserIdAndUserType(Long userId, String userType);
    
    @Modifying
    @Query("DELETE FROM Session s WHERE s.expiresAt < :now")
    void deleteExpiredSessions(@Param("now") LocalDateTime now);
    
    @Modifying
    @Query("DELETE FROM Session s WHERE s.userId = :userId AND s.userType = :userType")
    void deleteByUserIdAndUserType(@Param("userId") Long userId, @Param("userType") String userType);
}
