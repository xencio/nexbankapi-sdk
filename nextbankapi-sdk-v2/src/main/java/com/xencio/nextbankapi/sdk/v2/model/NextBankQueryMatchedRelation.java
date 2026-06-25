package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 银行流水数据模型
 * 包含银行流水相关信息
 */
public class NextBankQueryMatchedRelation {

    private String receiptFileName;
    private String uniqueNumber;
    public NextBankQueryMatchedRelation() {
    }

    public String getUniqueNumber() {
        return uniqueNumber;
    }

    public void setUniqueNumber(String uniqueNumber) {
        this.uniqueNumber = uniqueNumber;
    }

    public String getReceiptFileName() {
        return receiptFileName;
    }

    public void setReceiptFileName(String receiptFileName) {
        this.receiptFileName = receiptFileName;
    }
    @Override
    public String toString() {
        return "NextBankQueryMatchedRelation{" +
                "uniqueNumber='" + uniqueNumber + '\'' +
                ", receiptFileName='" + receiptFileName + '\'' +
                '}';
    }
}