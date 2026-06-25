package com.xencio.nextbankapi.sdk.v2.model;

public class NxbBankCBSAccount {

    private String bank;

    private String accountName;

    private String accountCode;

    private Integer viewDetailsTransactions;

    private String currency;

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }

    public Integer getViewDetailsTransactions() {
        return viewDetailsTransactions;
    }

    public void setViewDetailsTransactions(Integer viewDetailsTransactions) {
        this.viewDetailsTransactions = viewDetailsTransactions;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
