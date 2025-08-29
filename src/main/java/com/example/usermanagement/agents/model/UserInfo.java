package com.example.usermanagement.agents.model;

import com.example.usermanagement.agents.model.enumeration.Status;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.Instant;

@Embeddable
public class UserInfo {

    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    private Instant deleteDate;
    private Boolean adminUser;
    private Boolean emailPecVerified;
    private Boolean temporalPassword;

    public UserInfo() {
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Instant getDeleteDate() {
        return deleteDate;
    }

    public void setDeleteDate(Instant deleteDate) {
        this.deleteDate = deleteDate;
    }

    public Boolean getAdminUser() {
        return adminUser;
    }

    public void setAdminUser(Boolean adminUser) {
        this.adminUser = adminUser;
    }

    public Boolean getEmailPecVerified() {
        return emailPecVerified;
    }

    public void setEmailPecVerified(Boolean emailPecVerified) {
        this.emailPecVerified = emailPecVerified;
    }

    public Boolean getTemporalPassword() {
        return temporalPassword;
    }

    public void setTemporalPassword(Boolean temporalPassword) {
        this.temporalPassword = temporalPassword;
    }

    @Override
    public String toString() {
        return "UserInfo{" +
                "status=" + status +
                ", deleteDate=" + deleteDate +
                ", adminUser=" + adminUser +
                ", emailPecVerified=" + emailPecVerified +
                ", temporalPassword=" + temporalPassword +
                '}';
    }
}
