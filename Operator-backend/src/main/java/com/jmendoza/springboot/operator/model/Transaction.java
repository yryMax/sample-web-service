package com.jmendoza.springboot.operator.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

public class Transaction {
    private Long prisonId;
    private Long userId;
    private boolean cancelSuccess = false;
    private boolean transSuccess = false;
    private boolean isAvailable = true;
    private boolean ifExist = true;
    private boolean ifBought = false;
    
    public Transaction() { }

    public Long getPrisonId() {
        return this.prisonId;
    }
    public void setPrisonId(Long prisonId) {
        this.prisonId = prisonId;
    }
    public Long getUserId() {
        return this.userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public void setNotExist() {
        this.ifExist = false;
        this.isAvailable = false;
    }
    public void setBought () {
        this.ifBought = true;
        this.isAvailable = false;
    }
    public void transaction() {
        this.ifBought = true;
        this.isAvailable = false;
        this.transSuccess = true;
    }

    public boolean getIsAvailable() {
        return this.isAvailable;
    }
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    } 

    public boolean getIfExist() {
        return this.ifExist;
    }
    public void setIfExist(boolean ifExist) {
        this.ifExist = ifExist;
    }

    public boolean getIfBought() {
        return this.ifBought;
    }
    public void setIfBought(boolean ifBought) {
        this.ifBought = ifBought;
    }

    public boolean getTransSuccess() {
        return this.transSuccess;
    }
    public void setTransSuccess(boolean transSuccess) {
        this.transSuccess = transSuccess;
    }

    public boolean getCancelSuccess() {
        return this.cancelSuccess;
    }
    public void setCancelSuccess(boolean cancelSuccess) {
        this.cancelSuccess = cancelSuccess;
    }
    public void cancel() {
        this.cancelSuccess = true;
        this.isAvailable = true;
        this.ifBought = false;
        this.ifExist = true;
    }
}
