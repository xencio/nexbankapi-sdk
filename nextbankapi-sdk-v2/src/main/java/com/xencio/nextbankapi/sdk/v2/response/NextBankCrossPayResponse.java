package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankCrossPayResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 国际支付（境内外币支付、跨境支付）API响应类
 * 对应接口：/api/v2/payment/crossPay
 */
public class NextBankCrossPayResponse extends NextBankResponse {
    private NextBankCrossPayResult data;

    public NextBankCrossPayResult getData() {
        return data;
    }

    public void setData(NextBankCrossPayResult data) {
        this.data = data;
    }
}
