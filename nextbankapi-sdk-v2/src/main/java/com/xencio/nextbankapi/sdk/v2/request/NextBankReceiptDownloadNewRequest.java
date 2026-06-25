package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadNewResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadResponse;

/**
 * 银行回单下载请求对象
 * 对应接口：/api/v2/ebill/download
 */
public class NextBankReceiptDownloadNewRequest extends NextBankRequest<NextBankReceiptDownloadNewResponse> {

    private String accountNo;
    private String accountingDateId;

    public NextBankReceiptDownloadNewRequest() {
        setApiPath("/api/v2/ebill/download");
        setHttpMethod("GET");
        setResponseClass(NextBankReceiptDownloadNewResponse.class);
    }
    
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public void setAccountingDateId(String accountingDateId) {
        this.accountingDateId = accountingDateId;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankReceiptDownloadNewResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (accountNo != null) {
            queryParams.put("accountNo", accountNo);
        }
        if (accountingDateId != null) {
            queryParams.put("accountingDateId", accountingDateId);
        }
        return queryParams;
    }
}