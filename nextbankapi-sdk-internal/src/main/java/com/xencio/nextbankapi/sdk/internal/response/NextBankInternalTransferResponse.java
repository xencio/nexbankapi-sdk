package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalCommonPayResult;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalTransferResponse extends NextBankInternalResponse {
    private NextBankInternalCommonPayResult data;

    public NextBankInternalCommonPayResult getData() {
        return data;
    }

    public void setData(NextBankInternalCommonPayResult data) {
        this.data = data;
    }
}