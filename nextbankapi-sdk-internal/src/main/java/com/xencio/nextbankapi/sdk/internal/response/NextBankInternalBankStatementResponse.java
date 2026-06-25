package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalBankStatement;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalBankStatementResponse extends NextBankInternalResponse {
    private NextBankInternalBankStatement data;

    public NextBankInternalBankStatement getData() {
        return data;
    }
    public void setData(NextBankInternalBankStatement data) {
        this.data = data;
    }
}