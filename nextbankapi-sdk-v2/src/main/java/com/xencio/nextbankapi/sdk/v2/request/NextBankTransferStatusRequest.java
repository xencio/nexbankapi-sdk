package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankTransferStatusResponse;

/**
 * 转账状态查询请求对象
 * 对应接口：/api/v2/payment/transferStatus
 */
public class NextBankTransferStatusRequest extends NextBankRequest<NextBankTransferStatusResponse> {
    
    private String businessTransNo;
    
    public NextBankTransferStatusRequest() {
        setApiPath("/api/v2/payment/transferStatus");
        setHttpMethod("GET");
        setResponseClass(NextBankTransferStatusResponse.class);
    }
    
    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }
    
    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankTransferStatusResponse> addQueryParam(String key, String value) {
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