package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalEbillMode;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

public class NextBankInternalEbillModeResponse extends NextBankInternalResponse {
    private NextBankInternalEbillMode data;

    public NextBankInternalEbillMode getData() {
        return data;
    }

    public void setData(NextBankInternalEbillMode data) {
        this.data = data;
    }
}