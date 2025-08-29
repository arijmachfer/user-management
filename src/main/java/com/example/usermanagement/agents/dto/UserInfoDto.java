package com.example.usermanagement.agents.dto;

import java.time.Instant;

public class UserInfoDto {
    private String status;
    private Instant deleteDate;
    private boolean adminUser;
    private boolean emailPecVerified;
    private boolean temporalPassword;

    public UserInfoDto() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getDeleteDate() {
        return deleteDate;
    }

    public void setDeleteDate(Instant deleteDate) {
        this.deleteDate = deleteDate;
    }

    public boolean isAdminUser() {
        return adminUser;
    }

    public void setAdminUser(boolean adminUser) {
        this.adminUser = adminUser;
    }

    public boolean isEmailPecVerified() {
        return emailPecVerified;
    }

    public void setEmailPecVerified(boolean emailPecVerified) {
        this.emailPecVerified = emailPecVerified;
    }

    public boolean isTemporalPassword() {
        return temporalPassword;
    }

    public void setTemporalPassword(boolean temporalPassword) {
        this.temporalPassword = temporalPassword;
    }

    @Override
    public String toString() {
        return "UserInfoDto{" +
                "status='" + status + '\'' +
                ", deleteDate=" + deleteDate +
                ", adminUser=" + adminUser +
                ", emailPecVerified=" + emailPecVerified +
                ", temporalPassword=" + temporalPassword +
                '}';
    }
}
