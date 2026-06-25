package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 银行流水数据模型
 * 包含银行流水相关信息
 */
public class NextBankStatement {
    
    private String uniqueNumber;
    private String accountNo;
    private String accountName;
    private String currency;
    private String cashType;
    private String accountingDateId;
    private String transDate;
    private String transFlag;
    private String drAmount;
    private String crAmount;
    private String balanceAmount;
    private String customerName;
    private String customerAccountNo;
    private String customerBank;
    private String bankTrxNumber;
    private String userMemo;
    private String businessTransNo;
    private String createdTime;
    private String updatedTime;
    private String metaJson;

    public NextBankStatement() {
    }

    public String getUniqueNumber() {
        return uniqueNumber;
    }

    public void setUniqueNumber(String uniqueNumber) {
        this.uniqueNumber = uniqueNumber;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCashType() {
        return cashType;
    }

    public void setCashType(String cashType) {
        this.cashType = cashType;
    }

    public String getAccountingDateId() {
        return accountingDateId;
    }

    public void setAccountingDateId(String accountingDateId) {
        this.accountingDateId = accountingDateId;
    }

    public String getTransDate() {
        return transDate;
    }

    public void setTransDate(String transDate) {
        this.transDate = transDate;
    }

    public String getTransFlag() {
        return transFlag;
    }

    public void setTransFlag(String transFlag) {
        this.transFlag = transFlag;
    }

    public String getDrAmount() {
        return drAmount;
    }

    public void setDrAmount(String drAmount) {
        this.drAmount = drAmount;
    }

    public String getCrAmount() {
        return crAmount;
    }

    public void setCrAmount(String crAmount) {
        this.crAmount = crAmount;
    }

    public String getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(String balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerAccountNo() {
        return customerAccountNo;
    }

    public void setCustomerAccountNo(String customerAccountNo) {
        this.customerAccountNo = customerAccountNo;
    }

    public String getCustomerBank() {
        return customerBank;
    }

    public void setCustomerBank(String customerBank) {
        this.customerBank = customerBank;
    }

    public String getBankTrxNumber() {
        return bankTrxNumber;
    }

    public void setBankTrxNumber(String bankTrxNumber) {
        this.bankTrxNumber = bankTrxNumber;
    }

    public String getUserMemo() {
        return userMemo;
    }

    public void setUserMemo(String userMemo) {
        this.userMemo = userMemo;
    }

    public String getBusinessTransNo() {
        return businessTransNo;
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    public String getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }

    public String getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(String updatedTime) {
        this.updatedTime = updatedTime;
    }

    public String getMetaJson() {
        return metaJson;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }

    @Override
    public String toString() {
        return "NextBankStatement{" +
                "uniqueNumber='" + uniqueNumber + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", accountName='" + accountName + '\'' +
                ", currency='" + currency + '\'' +
                ", accountingDateId='" + accountingDateId + '\'' +
                ", transDate='" + transDate + '\'' +
                ", transFlag='" + transFlag + '\'' +
                ", drAmount='" + drAmount + '\'' +
                ", crAmount='" + crAmount + '\'' +
                ", balanceAmount='" + balanceAmount + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerAccountNo='" + customerAccountNo + '\'' +
                ", customerBank='" + customerBank + '\'' +
                ", bankTrxNumber='" + bankTrxNumber + '\'' +
                ", userMemo='" + userMemo + '\'' +
                ", businessTransNo='" + businessTransNo + '\'' +
                ", createdTime='" + createdTime + '\'' +
                ", updatedTime='" + updatedTime + '\'' +
                ", metaJson='" + metaJson + '\'' +
                '}';
    }
}