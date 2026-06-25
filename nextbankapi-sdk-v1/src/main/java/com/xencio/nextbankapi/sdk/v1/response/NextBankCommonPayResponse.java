package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.model.NextBankCommonPayResult;
import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;

/**
 * 通用支付API响应类
 * 对应接口：/api/v1/payment/commonPay
 */
public class NextBankCommonPayResponse extends NextBankResponse{
    private NextBankCommonPayResult data;

    public NextBankCommonPayResult getData() {
        return data;
    }
}