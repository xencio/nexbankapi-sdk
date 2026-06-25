package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalAccountBalance;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

public class NextBankInternalAccountBalanceResponse extends NextBankInternalResponse {
    private NextBankInternalAccountBalance data;

    public NextBankInternalAccountBalance getData() {
        return data;
    }

    public void setData(NextBankInternalAccountBalance data) {
        this.data = data;
    }
}