package com.tiocloud.chat.feature.signin.adapter;

public class SignInItemEntity {
    private int day;           // 第几天
    private String status;     // 签到状态 (如"未签到")
    private String amount;     // 钻石数量 (如"10钻")
    private boolean isSigned;  // 是否已签到
    
    public SignInItemEntity(int day, String status, String amount, boolean isSigned) {
        this.day = day;
        this.status = status;
        this.amount = amount;
        this.isSigned = isSigned;
    }
    
    // Getters and Setters
    public int getDay() {
        return day;
    }
    
    public void setDay(int day) {
        this.day = day;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getAmount() {
        return amount;
    }
    
    public void setAmount(String amount) {
        this.amount = amount;
    }
    
    public boolean isSigned() {
        return isSigned;
    }
    
    public void setSigned(boolean signed) {
        isSigned = signed;
    }
}
