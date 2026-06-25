package com.xencio.nextbankapi.sdk.v2.model;

/**
 * 转账状态枚举
 */
public enum NextBankTransferStatusEnum {
    X0000("X0000", "支付成功"),
    X5554("X5554", "支付单不存在"),
    X5555("X5555", "银行处理中"),
    X5556("X5556", "支付结果未知"),
    X9997("X9997", "已退款"),
    X9999("X9999", "支付失败");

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