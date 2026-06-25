package com.xencio.nextbankapi.sdk.v1.model;

/**
 * 转账状态枚举
 */
public enum NextBankTransferStatusEnum {
    P0000("P0000", "支付成功"),
    P4445("P4445", "待发送付款指令"),
    P5554("P5554", "支付单不存在"),
    P5555("P5555", "银行处理中"),
    P5556("P5556", "支付结果未知"),
    P9999("P9999", "支付失败");

    private final String code;
    private final String description;

    NextBankTransferStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据编码获取枚举值
     *
     * @param code 编码
     * @return 枚举值
     */
    public static NextBankTransferStatusEnum fromCode(String code) {
        for (NextBankTransferStatusEnum status : NextBankTransferStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown transfer status code: " + code);
    }
}