package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankGlobalTransferResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 全球支付API响应类
 * 对应接口：/api/v2/payment/globalTransfer
 */
public class NextBankGlobalTransferResponse extends NextBankResponse {
    private NextBankGlobalTransferResult data;

    public NextBankGlobalTransferResult getData() {
        return data;
    }

    public void setData(NextBankGlobalTransferResult data) {
        this.data = data;
    }
}
