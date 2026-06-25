package com.xencio.nextbankapi.sdk.v1.model;

/**
 * 通用支付数据模型
 * 包含通用支付信息
 */
public class NextBankCommonPayResult {
    
    private String businessTransNo;
    private String paySerialNo;

    public NextBankCommonPayResult() {
    }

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
        return "NextBankCommonPay{" +
                "businessTransNo='" + businessTransNo + '\'' +
                ", paySerialNo='" + paySerialNo + '\'' +
                '}';
    }
}