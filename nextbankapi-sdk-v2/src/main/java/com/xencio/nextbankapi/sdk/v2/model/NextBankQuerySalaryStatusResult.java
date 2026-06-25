package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

/**
 * 代发状态查询返回结果
 * 对应接口：/api/v2/payment/querySalaryStatus
 */
public class NextBankQuerySalaryStatusResult {

    /** 外部交易流水号，业务唯一编号，长度<=100 */
    private String businessTransNo;

    /** 异常信息，当汇总单状态交易失败或者交易结果未知时返回 */
    private String exceptionMessage;

    /** 列表信息域，最大5000 */
    private List<NextBankQuerySalaryStatusItem> list;

    /** 内部交易流水号，资金系统返回 */
    private String paySerialNo;

    /** 汇总状态描述 */
    private String transferMessage;

    /** 汇总状态：待发送指令，银行处理中，交易成功，交易失败，交易结果未知，部分结果未知，部分失败 */
    private String transferStatus;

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

    public List<NextBankQuerySalaryStatusItem> getList() {
        return list;
    }

    public void setList(List<NextBankQuerySalaryStatusItem> list) {
        this.list = list;
    }

    public String getPaySerialNo() {
        return paySerialNo;
    }

    public void setPaySerialNo(String paySerialNo) {
        this.paySerialNo = paySerialNo;
    }

    public String getTransferMessage() {
        return transferMessage;
    }

    public void setTransferMessage(String transferMessage) {
        this.transferMessage = transferMessage;
    }

    public String getTransferStatus() {
        return transferStatus;
    }

    public void setTransferStatus(String transferStatus) {
        this.transferStatus = transferStatus;
    }

    @Override
    public String toString() {
        return "NextBankQuerySalaryStatusResult{" +
                "businessTransNo='" + businessTransNo + '\'' +
                ", exceptionMessage='" + exceptionMessage + '\'' +
                ", list=" + list +
                ", paySerialNo='" + paySerialNo + '\'' +
                ", transferMessage='" + transferMessage + '\'' +
                ", transferStatus='" + transferStatus + '\'' +
                '}';
    }
}
