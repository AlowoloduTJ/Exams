package com.cems.dto;

public class LoginResponse {
    private String token;
    private String tokenType = "Bearer";
    private Long userId;
    private String matricNumber;
    private String fullName;
    private String role;
    private Long examId;
    private boolean faceVerificationRequired;
    
    public LoginResponse() {
    }
    
    public LoginResponse(String token, Long userId, String matricNumber, String fullName, String role) {
        this.token = token;
        this.userId = userId;
        this.matricNumber = matricNumber;
        this.fullName = fullName;
        this.role = role;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getTokenType() {
        return tokenType;
    }
    
    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getMatricNumber() {
        return matricNumber;
    }
    
    public void setMatricNumber(String matricNumber) {
        this.matricNumber = matricNumber;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public Long getExamId() {
        return examId;
    }
    
    public void setExamId(Long examId) {
        this.examId = examId;
    }
    
    public boolean isFaceVerificationRequired() {
        return faceVerificationRequired;
    }
    
    public void setFaceVerificationRequired(boolean faceVerificationRequired) {
        this.faceVerificationRequired = faceVerificationRequired;
    }
}
