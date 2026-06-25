package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 转账状态数据模型
 * 包含转账状态信息
 */
public class NextBankTransferStatusResult {
    
    private String paySerialNo;
    private String transferStatus;
    private String transferMessage;
    private String businessTransNo;
    private String exceptionMessage;

    public NextBankTransferStatusResult() {
    }

    public String getPaySerialNo() {
        return paySerialNo;
    }

    public void setPaySerialNo(String paySerialNo) {
        this.paySerialNo = paySerialNo;
    }

    public String getTransferStatus() {
        return transferStatus;
    }

    public void setTransferStatus(String transferStatus) {
        this.transferStatus = transferStatus;
    }

    public String getTransferMessage() {
        return transferMessage;
    }

    public void setTransferMessage(String transferMessage) {
        this.transferMessage = transferMessage;
    }

    public String getBusinessTransNo() {
        return businessTransNo;
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    public String getExceptionMessage() {
        return exceptionMessage;
    }

    public void setExceptionMessage(String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
    }

    @Override
    public String toString() {
        return "NextBankTransferStatus{" +
                "paySerialNo='" + paySerialNo + '\'' +
                ", transferStatus='" + transferStatus + '\'' +
                ", transferMessage='" + transferMessage + '\'' +
                ", businessTransNo='" + businessTransNo + '\'' +
                ", exceptionMessage='" + exceptionMessage + '\'' +
                '}';
    }
}