package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadResponse;

/**
 * 银行回单下载请求对象
 * 对应接口：/api/v2/bs/ebill
 */
public class NextBankReceiptDownloadRequest extends NextBankRequest<NextBankReceiptDownloadResponse> {
    
    private String uniqueNumber;
    private String businessTransNo;
    
    public NextBankReceiptDownloadRequest() {
        setApiPath("/api/v2/bs/ebill/download");
        setHttpMethod("GET");
        setResponseClass(NextBankReceiptDownloadResponse.class);
    }
    
    public void setUniqueNumber(String uniqueNumber) {
        this.uniqueNumber = uniqueNumber;
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankReceiptDownloadResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (uniqueNumber != null) {
            queryParams.put("uniqueNumber", uniqueNumber);
        }
        if (businessTransNo != null) {
            queryParams.put("businessTransNo", businessTransNo);
        }
        return queryParams;
    }
}