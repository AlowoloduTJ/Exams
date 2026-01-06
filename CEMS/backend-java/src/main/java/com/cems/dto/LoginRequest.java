package com.cems.dto;

import javax.validation.constraints.NotBlank;

public class LoginRequest {
    @NotBlank(message = "Matric number is required")
    private String matricNumber;
    
    @NotBlank(message = "Password is required")
    private String password;
    
    private String deviceId;
    private String deviceInfo;
    
    public LoginRequest() {
    }
    
    public LoginRequest(String matricNumber, String password, String deviceId, String deviceInfo) {
        this.matricNumber = matricNumber;
        this.password = password;
        this.deviceId = deviceId;
        this.deviceInfo = deviceInfo;
    }
    
    public String getMatricNumber() {
        return matricNumber;
    }
    
    public void setMatricNumber(String matricNumber) {
        this.matricNumber = matricNumber;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
    
    public String getDeviceInfo() {
        return deviceInfo;
    }
    
    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }
}
