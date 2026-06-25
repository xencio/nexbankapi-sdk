package com.xencio.nextbankapi.sdk.v2.model;

import java.math.BigDecimal;

/**
 * 账户余额数据模型
 * 包含账户余额相关信息
 */
public class NextBankAccountBalance {
    
    private String accountName;
    private String accountNo;
    private Integer dateId;
    private BigDecimal closeBalance;
    private String currency;

    public NextBankAccountBalance() {
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public Integer getDateId() {
        return dateId;
    }

    public void setDateId(Integer dateId) {
        this.dateId = dateId;
    }

    public BigDecimal getCloseBalance() {
        return closeBalance;
    }

    public void setCloseBalance(BigDecimal closeBalance) {
        this.closeBalance = closeBalance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String toString() {
        return "NextBankAccountBalance{" +
                "accountName='" + accountName + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", currency='" + currency + '\'' +
                ", dateId=" + dateId +
                ", closeBalance=" + closeBalance +
                '}';
    }
}