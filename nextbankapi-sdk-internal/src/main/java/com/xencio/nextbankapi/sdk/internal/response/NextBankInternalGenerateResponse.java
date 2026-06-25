package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalEbillGenerateResult;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalGenerateResponse extends NextBankInternalResponse {
    private NextBankInternalEbillGenerateResult data;

    public NextBankInternalEbillGenerateResult getData() {
        return data;
    }

    public void setData(NextBankInternalEbillGenerateResult data) {
        this.data = data;
    }
}