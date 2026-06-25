package com.xencio.nextbankapi.sdk.v1.model;

import java.math.BigDecimal;

/**
 * 账户余额数据模型
 * 包含账户余额相关信息
 */
public class NextBankAccountBalance {
    
    private String accountName;
    private String accountNo;
    private Integer dateId;
    private BigDecimal endBalance;
    private String enterpriseName;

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

    public BigDecimal getEndBalance() {
        return endBalance;
    }

    public void setEndBalance(BigDecimal endBalance) {
        this.endBalance = endBalance;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    @Override
    public String toString() {
        return "NextBankAccountBalance{" +
                "accountName='" + accountName + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", dateId=" + dateId +
                ", endBalance=" + endBalance +
                ", enterpriseName='" + enterpriseName + '\'' +
                '}';
    }
}