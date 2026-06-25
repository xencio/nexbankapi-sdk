package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 代发状态查询明细
 * 对应接口：/api/v2/payment/querySalaryStatus
 */
public class NextBankQuerySalaryStatusItem {

    /** 明细异常信息，当明细支付状态失败或者交易结果未知时返回 */
    private String itemExceptionMessage;

    /** 外部明细交易流水号，业务方维度全局唯一，≤100 */
    private String itemTransNo;

    /** 明细状态描述 */
    private String itemTranserMessage;

    /** 明细状态：交易成功，交易失败，交易结果未知 */
    private String itemTransferStatus;

    public String getItemExceptionMessage() {
        return itemExceptionMessage;
    }

    public void setItemExceptionMessage(String itemExceptionMessage) {
        this.itemExceptionMessage = itemExceptionMessage;
    }

    public String getItemTransNo() {
        return itemTransNo;
    }

    public void setItemTransNo(String itemTransNo) {
        this.itemTransNo = itemTransNo;
    }

    public String getItemTranserMessage() {
        return itemTranserMessage;
    }

    public void setItemTranserMessage(String itemTranserMessage) {
        this.itemTranserMessage = itemTranserMessage;
    }

    public String getItemTransferStatus() {
        return itemTransferStatus;
    }

    public void setItemTransferStatus(String itemTransferStatus) {
        this.itemTransferStatus = itemTransferStatus;
    }

    @Override
    public String toString() {
        return "NextBankQuerySalaryStatusItem{" +
                "itemExceptionMessage='" + itemExceptionMessage + '\'' +
                ", itemTransNo='" + itemTransNo + '\'' +
                ", itemTranserMessage='" + itemTranserMessage + '\'' +
                ", itemTransferStatus='" + itemTransferStatus + '\'' +
                '}';
    }
}
