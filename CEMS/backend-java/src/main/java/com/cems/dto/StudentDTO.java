package com.cems.dto;

import java.time.LocalDateTime;

public class StudentDTO {
    private Long id;
    private String matricNumber;
    private String fullName;
    private String email;
    private String password;
    private String passportPhoto;
    private Long facultyId;
    private String facultyName;
    private Long departmentId;
    private String departmentName;
    private Double classAttendance;
    private Double continuousAssessmentScore;
    private String status; // ACTIVE, SUSPENDED, GRADUATED
    private String deviceId;
    private LocalDateTime lastLogin;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public StudentDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getPassportPhoto() {
        return passportPhoto;
    }
    
    public void setPassportPhoto(String passportPhoto) {
        this.passportPhoto = passportPhoto;
    }
    
    public Long getFacultyId() {
        return facultyId;
    }
    
    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }
    
    public String getFacultyName() {
        return facultyName;
    }
    
    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }
    
    public Long getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    public Double getClassAttendance() {
        return classAttendance;
    }
    
    public void setClassAttendance(Double classAttendance) {
        this.classAttendance = classAttendance;
    }
    
    public Double getContinuousAssessmentScore() {
        return continuousAssessmentScore;
    }
    
    public void setContinuousAssessmentScore(Double continuousAssessmentScore) {
        this.continuousAssessmentScore = continuousAssessmentScore;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
    
    public LocalDateTime getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
