package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 全球支付返回结果
 * 对应接口：/api/v2/payment/globalTransfer
 */
public class NextBankGlobalTransferResult {

    /** 外部交易流水号 */
    private String businessTransNo;

    /** 内部交易流水号 */
    private String paySerialNo;

    public String getBusinessTransNo() {
        return businessTransNo;
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    public String getPaySerialNo() {
        return paySerialNo;
    }

    public void setPaySerialNo(String paySerialNo) {
        this.paySerialNo = paySerialNo;
    }

    @Override
    public String toString() {
        return "NextBankGlobalTransferResult{" +
                "businessTransNo='" + businessTransNo + '\'' +
                ", paySerialNo='" + paySerialNo + '\'' +
                '}';
    }
}
