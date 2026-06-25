package com.xencio.nextbankapi.sdk.internal.model;

/**
 * 转账状态数据模型
 * 包含转账状态信息
 */
public class NextBankInternalTransferStatusResult {

    private String paySerialNo;
    private String transferStatus;
    private String transferMessage;
    private String businessTransNo;

    public NextBankInternalTransferStatusResult() {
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

    @Override
    public String toString() {
        return "NextBankTransferStatus{" +
                "paySerialNo='" + paySerialNo + '\'' +
                ", transferStatus='" + transferStatus + '\'' +
                ", transferMessage='" + transferMessage + '\'' +
                ", businessTransNo='" + businessTransNo + '\'' +
                '}';
    }
}