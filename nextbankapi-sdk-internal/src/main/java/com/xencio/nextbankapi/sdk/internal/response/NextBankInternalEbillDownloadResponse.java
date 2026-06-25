package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalEbillDownloadResult;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalEbillDownloadResponse extends NextBankInternalResponse {
    private NextBankInternalEbillDownloadResult data;

    public NextBankInternalEbillDownloadResult getData() {
        return data;
    }

    public void setData(NextBankInternalEbillDownloadResult data) {
        this.data = data;
    }
}