package com.example.usermanagement.agents.dto;

import com.example.usermanagement.agents.model.enumeration.Gender;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Set;

public class AgentDto {
    private String userId;
    private String username;
    private String fullName;
    private Gender gender;
    private String email;
    private String emailPec;
    private Set<RoleDto> roles;
    private LocalDate dateOfBirth;
    private Instant lastLogin;
    private Instant createdAt;
    private Boolean active;
    private UserInfoDto userInfo;
    private AddressDto userAddress;

    public AgentDto() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmailPec() {
        return emailPec;
    }

    public void setEmailPec(String emailPec) {
        this.emailPec = emailPec;
    }

    public Set<RoleDto> getRoles() {
        return roles;
    }

    public void setRoles(Set<RoleDto> roles) {
        this.roles = roles;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Instant getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Instant lastLogin) {
        this.lastLogin = lastLogin;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public UserInfoDto getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfoDto userInfo) {
        this.userInfo = userInfo;
    }

    public AddressDto getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(AddressDto userAddress) {
        this.userAddress = userAddress;
    }

    @Override
    public String toString() {
        return "AgentDto{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", fullName='" + fullName + '\'' +
                ", gender=" + gender +
                ", email='" + email + '\'' +
                ", emailPec='" + emailPec + '\'' +
                ", roles=" + roles +
                ", dateOfBirth=" + dateOfBirth +
                ", lastLogin=" + lastLogin +
                ", createdAt=" + createdAt +
                ", active=" + active +
                ", userInfo=" + userInfo +
                ", userAddress=" + userAddress +
                '}';
    }
}
