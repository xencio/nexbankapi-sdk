package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 代发接口返回结果
 * 对应接口：/api/v2/payment/salaryPay
 */
public class NextBankSalaryPayResult {

    /** 外部交易流水号，业务唯一编号，长度<=100 */
    private String businessTransNo;

    /** 内部交易流水号，资金系统返回 */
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
        return "NextBankSalaryPayResult{" +
                "businessTransNo='" + businessTransNo + '\'' +
                ", paySerialNo='" + paySerialNo + '\'' +
                '}';
    }
}
