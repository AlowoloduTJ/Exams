package com.cems.service;

import com.cems.dto.LoginRequest;
import com.cems.dto.LoginResponse;
import com.cems.exception.SingleDeviceViolationException;
import com.cems.exception.UnauthorizedException;
import com.cems.model.Session;
import com.cems.model.Student;
import com.cems.repository.SessionRepository;
import com.cems.repository.StudentRepository;
import com.cems.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AuthService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private SessionRepository sessionRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenProvider tokenProvider;
    
    @Autowired
    private SessionManagementService sessionManagementService;
    
    private static final long SESSION_DURATION_HOURS = 24;
    
    public LoginResponse loginStudent(LoginRequest request, String ipAddress, String userAgent) {
        Student student = studentRepository.findByMatricNumber(request.getMatricNumber())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        
        if (!passwordEncoder.matches(request.getPassword(), student.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        if (!"ACTIVE".equals(student.getStatus())) {
            throw new UnauthorizedException("Account is not active");
        }
        
        // Check for single device login
        String deviceId = request.getDeviceId();
        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = generateDeviceId(ipAddress, userAgent);
        }
        
        List<Session> existingSessions = sessionRepository.findByUserIdAndUserType(
                student.getId(), "STUDENT");
        
        for (Session session : existingSessions) {
            if (!session.getDeviceId().equals(deviceId)) {
                throw new SingleDeviceViolationException(
                        "Another device is already logged in. Please logout from other device first.");
            }
        }
        
        // Create or update session
        Session session = sessionRepository
                .findByUserIdAndUserTypeAndDeviceId(student.getId(), "STUDENT", deviceId)
                .orElse(new Session());
        
        session.setUserId(student.getId());
        session.setUserType("STUDENT");
        session.setDeviceId(deviceId);
        session.setDeviceInfo(request.getDeviceInfo());
        session.setIpAddress(ipAddress);
        session.setUserAgent(userAgent);
        session.setExpiresAt(LocalDateTime.now().plusHours(SESSION_DURATION_HOURS));
        
        String token = tokenProvider.generateTokenFromUsername(student.getMatricNumber());
        session.setTokenHash(hashToken(token));
        sessionRepository.save(session);
        
        // Update student device info
        student.setDeviceId(deviceId);
        student.setDeviceInfo(request.getDeviceInfo());
        student.setLastLogin(LocalDateTime.now());
        studentRepository.save(student);
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUserId(student.getId());
        response.setMatricNumber(student.getMatricNumber());
        response.setFullName(student.getFullName());
        response.setRole("STUDENT");
        response.setFaceVerificationRequired(true);
        
        return response;
    }
    
    public void logout(Long userId, String userType, String deviceId) {
        sessionRepository.findByUserIdAndUserTypeAndDeviceId(userId, userType, deviceId)
                .ifPresent(sessionRepository::delete);
    }
    
    private String generateDeviceId(String ipAddress, String userAgent) {
        return ipAddress + "-" + (userAgent != null ? userAgent.hashCode() : "unknown");
    }
    
    private String hashToken(String token) {
        return String.valueOf(token.hashCode());
    }
}
