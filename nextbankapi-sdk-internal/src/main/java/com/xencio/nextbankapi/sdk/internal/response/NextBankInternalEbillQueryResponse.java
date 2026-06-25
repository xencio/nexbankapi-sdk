package com.xencio.nextbankapi.sdk.internal.response;

import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalEbillQueryResult;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.Map;

public class NextBankInternalEbillQueryResponse extends NextBankInternalResponse {

    private NextBankInternalEbillQueryResult data;

    public NextBankInternalEbillQueryResult getData() {
        return data;
    }

    public void setData(NextBankInternalEbillQueryResult data) {
        this.data = data;
    }
}