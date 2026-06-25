package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalTransferStatusResult;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalTransferStatusResponse extends NextBankInternalResponse {
    private NextBankInternalTransferStatusResult data;

    public NextBankInternalTransferStatusResult getData() {
        return data;
    }

    public void setData(NextBankInternalTransferStatusResult data) {
        this.data = data;
    }
}