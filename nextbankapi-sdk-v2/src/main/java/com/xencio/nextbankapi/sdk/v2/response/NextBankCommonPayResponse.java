package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankCommonPayResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 通用支付API响应类
 * 对应接口：/api/v2/payment/commonPay
 */
public class NextBankCommonPayResponse extends NextBankResponse{
    private NextBankCommonPayResult data;

    public NextBankCommonPayResult getCommonPayResult() {
        return data;
    }
}