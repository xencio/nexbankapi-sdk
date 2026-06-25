package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 账户签约状态数据模型
 * 包含账户签约状态相关信息
 */
public class NextBankAccount {
    
    private String bank;
    private String bankName;
    private String currency;
    private String signTime;
    private String accountNo;
    private String accountName;
    private String enterpriseName;
    private Integer accountStatus;
    private Integer viewBalanceAccount;
    private Integer viewElectronicReceipt;
    private Integer tradingTransferPayment;
    private Integer viewDetailsTransactions;
    private String accountStatusDescription;
    private String metaJson;
    private String directConnectType;

    private String uuid;

    private String countryOpeningAddress;

    public NextBankAccount() {
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSignTime() {
        return signTime;
    }

    public void setSignTime(String signTime) {
        this.signTime = signTime;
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

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Integer getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(Integer accountStatus) {
        this.accountStatus = accountStatus;
    }

    public Integer getViewBalanceAccount() {
        return viewBalanceAccount;
    }

    public void setViewBalanceAccount(Integer viewBalanceAccount) {
        this.viewBalanceAccount = viewBalanceAccount;
    }

    public Integer getViewElectronicReceipt() {
        return viewElectronicReceipt;
    }

    public void setViewElectronicReceipt(Integer viewElectronicReceipt) {
        this.viewElectronicReceipt = viewElectronicReceipt;
    }

    public Integer getTradingTransferPayment() {
        return tradingTransferPayment;
    }

    public void setTradingTransferPayment(Integer tradingTransferPayment) {
        this.tradingTransferPayment = tradingTransferPayment;
    }

    public Integer getViewDetailsTransactions() {
        return viewDetailsTransactions;
    }

    public void setViewDetailsTransactions(Integer viewDetailsTransactions) {
        this.viewDetailsTransactions = viewDetailsTransactions;
    }

    public String getAccountStatusDescription() {
        return accountStatusDescription;
    }

    public void setAccountStatusDescription(String accountStatusDescription) {
        this.accountStatusDescription = accountStatusDescription;
    }

    public String getMetaJson() {
        return metaJson;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }

    public String getDirectConnectType() {
        return directConnectType;
    }

    public void setDirectConnectType(String directConnectType) {
        this.directConnectType = directConnectType;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCountryOpeningAddress() {
        return countryOpeningAddress;
    }

    public void setCountryOpeningAddress(String countryOpeningAddress) {
        this.countryOpeningAddress = countryOpeningAddress;
    }

    @Override
    public String toString() {
        return "NextAccountSignStatus{" +
                "bank='" + bank + '\'' +
                ", bankName='" + bankName + '\'' +
                ", currency='" + currency + '\'' +
                ", signTime='" + signTime + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", accountName='" + accountName + '\'' +
                ", accountStatus=" + accountStatus +
                ", viewBalanceAccount=" + viewBalanceAccount +
                ", viewElectronicReceipt=" + viewElectronicReceipt +
                ", tradingTransferPayment=" + tradingTransferPayment +
                ", viewDetailsTransactions=" + viewDetailsTransactions +
                ", accountStatusDescription='" + accountStatusDescription + '\'' +
                ", metaJson='" + metaJson + '\'' +
                ", directConnectType='" + directConnectType + '\'' +
                ", uuid='" + uuid + '\'' +
                ", countryOpeningAddress='" + countryOpeningAddress + '\'' +
                '}';
    }
}