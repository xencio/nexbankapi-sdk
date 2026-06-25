package com.xencio.nextbankapi.sdk.internal.request;

import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalTransferStatusResponse;

import java.util.Locale;

public class NextBankInternalTransferStatusRequest extends NextBankInternalRequest<NextBankInternalTransferStatusResponse> {

    private String businessTransNo;

    public NextBankInternalTransferStatusRequest() {
        setApiPath("/api/v1/payment/transferStatus");
        setHttpMethod("GET");
        setResponseClass(NextBankInternalTransferStatusResponse.class);
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }

    @Override
    public NextBankInternalRequest<NextBankInternalTransferStatusResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }

    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (businessTransNo != null) {
            queryParams.put("businessTransNo", businessTransNo);
        }
        return queryParams;
    }
}