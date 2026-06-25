package com.xencio.nextbankapi.sdk.v1.model;

/**
 * 银行流水数据模型
 * 包含银行流水相关信息
 */
public class NextBankStatement {
    
    private String uniqueNumber;
    private String bankStatementId;
    private String accountName;
    private String accountMaskNo;
    private String bank;
    private String bankFullName;
    private String currency;
    private String accountingDateId;
    private String trxDate;
    private String transFlag;
    private String transAmount;
    private String drAmount;
    private String crAmount;
    private String balanceAmount;
    private String customerName;
    private String customerAccountMaskNo;
    private String customerBank;
    private String customerReference;
    private String bankComments;
    private String bankTrxNumber;
    private String cashType;
    private String userRemarks;
    private String userMemo;
    private String bankReceipts;
    private String instructionId;
    private String createDate;

    public NextBankStatement() {
    }

    public String getUniqueNumber() {
        return uniqueNumber;
    }

    public void setUniqueNumber(String uniqueNumber) {
        this.uniqueNumber = uniqueNumber;
    }

    public String getBankStatementId() {
        return bankStatementId;
    }

    public void setBankStatementId(String bankStatementId) {
        this.bankStatementId = bankStatementId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountMaskNo() {
        return accountMaskNo;
    }

    public void setAccountMaskNo(String accountMaskNo) {
        this.accountMaskNo = accountMaskNo;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getBankFullName() {
        return bankFullName;
    }

    public void setBankFullName(String bankFullName) {
        this.bankFullName = bankFullName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getAccountingDateId() {
        return accountingDateId;
    }

    public void setAccountingDateId(String accountingDateId) {
        this.accountingDateId = accountingDateId;
    }

    public String getTrxDate() {
        return trxDate;
    }

    public void setTrxDate(String trxDate) {
        this.trxDate = trxDate;
    }

    public String getTransFlag() {
        return transFlag;
    }

    public void setTransFlag(String transFlag) {
        this.transFlag = transFlag;
    }

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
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

    public String getCustomerAccountMaskNo() {
        return customerAccountMaskNo;
    }

    public void setCustomerAccountMaskNo(String customerAccountMaskNo) {
        this.customerAccountMaskNo = customerAccountMaskNo;
    }

    public String getCustomerBank() {
        return customerBank;
    }

    public void setCustomerBank(String customerBank) {
        this.customerBank = customerBank;
    }

    public String getCustomerReference() {
        return customerReference;
    }

    public void setCustomerReference(String customerReference) {
        this.customerReference = customerReference;
    }

    public String getBankComments() {
        return bankComments;
    }

    public void setBankComments(String bankComments) {
        this.bankComments = bankComments;
    }

    public String getBankTrxNumber() {
        return bankTrxNumber;
    }

    public void setBankTrxNumber(String bankTrxNumber) {
        this.bankTrxNumber = bankTrxNumber;
    }

    public String getCashType() {
        return cashType;
    }

    public void setCashType(String cashType) {
        this.cashType = cashType;
    }

    public String getUserRemarks() {
        return userRemarks;
    }

    public void setUserRemarks(String userRemarks) {
        this.userRemarks = userRemarks;
    }

    public String getUserMemo() {
        return userMemo;
    }

    public void setUserMemo(String userMemo) {
        this.userMemo = userMemo;
    }

    public String getBankReceipts() {
        return bankReceipts;
    }

    public void setBankReceipts(String bankReceipts) {
        this.bankReceipts = bankReceipts;
    }

    public String getInstructionId() {
        return instructionId;
    }

    public void setInstructionId(String instructionId) {
        this.instructionId = instructionId;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return "NextBankStatement{" +
                "uniqueNumber='" + uniqueNumber + '\'' +
                ", bankStatementId='" + bankStatementId + '\'' +
                ", accountName='" + accountName + '\'' +
                ", accountMaskNo='" + accountMaskNo + '\'' +
                ", bank='" + bank + '\'' +
                ", bankFullName='" + bankFullName + '\'' +
                ", currency='" + currency + '\'' +
                ", accountingDateId='" + accountingDateId + '\'' +
                ", trxDate='" + trxDate + '\'' +
                ", transFlag='" + transFlag + '\'' +
                ", transAmount='" + transAmount + '\'' +
                ", drAmount='" + drAmount + '\'' +
                ", crAmount='" + crAmount + '\'' +
                ", balanceAmount='" + balanceAmount + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerAccountMaskNo='" + customerAccountMaskNo + '\'' +
                ", customerBank='" + customerBank + '\'' +
                ", customerReference='" + customerReference + '\'' +
                ", bankComments='" + bankComments + '\'' +
                ", bankTrxNumber='" + bankTrxNumber + '\'' +
                ", cashType='" + cashType + '\'' +
                ", userRemarks='" + userRemarks + '\'' +
                ", userMemo='" + userMemo + '\'' +
                ", bankReceipts='" + bankReceipts + '\'' +
                ", instructionId='" + instructionId + '\'' +
                ", createDate='" + createDate + '\'' +
                '}';
    }
}