package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankMonthStatementZipDownloadResponse;

/**
 * 月账单下载请求对象
 * 对应接口：/api/v2/bs/monthstatement/download
 */
public class NextBankMonthStatementZipDownloadRequest extends NextBankRequest<NextBankMonthStatementZipDownloadResponse> {

    private String accountNo;
    private Integer transactionStartMonthId;
    private Integer transactionEndMonthId;

    public NextBankMonthStatementZipDownloadRequest() {
        setApiPath("/api/v2/bs/monthstatement/download");
        setHttpMethod("GET");
        setResponseClass(NextBankMonthStatementZipDownloadResponse.class);
    }
    
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public void setTransactionStartMonthId(Integer transactionStartMonthId) {
        this.transactionStartMonthId = transactionStartMonthId;
    }

    public void setTransactionEndMonthId(Integer transactionEndMonthId) {
        this.transactionEndMonthId = transactionEndMonthId;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankMonthStatementZipDownloadResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (accountNo != null) {
            queryParams.put("accountNo", accountNo);
        }
        if (transactionStartMonthId != null) {
            queryParams.put("transactionStartMonthId", String.valueOf(transactionStartMonthId));
        }
        if (transactionEndMonthId != null) {
            queryParams.put("transactionEndMonthId", String.valueOf(transactionEndMonthId));
        }
        return queryParams;
    }
}