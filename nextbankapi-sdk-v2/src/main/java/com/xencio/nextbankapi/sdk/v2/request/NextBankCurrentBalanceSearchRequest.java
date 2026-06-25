package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankAccountBalanceSearchResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCurrentBalanceSearchResponse;

/**
 * 账户实时余额查询请求对象
 * 对应接口：/api/v2/bs/dailyBalance
 */
public class NextBankCurrentBalanceSearchRequest extends NextBankRequest<NextBankCurrentBalanceSearchResponse> {

    private String accountNo;
    private String currency;
    private String metaJson;

    public NextBankCurrentBalanceSearchRequest() {
        setApiPath("/api/v2/balance/current");
        setHttpMethod("GET");
        setResponseClass(NextBankCurrentBalanceSearchResponse.class);
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankCurrentBalanceSearchResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (accountNo != null) {
            queryParams.put("accountNo", accountNo);
        }
        if (currency != null) {
            queryParams.put("currency", currency);
        }
        if (metaJson != null) {
            queryParams.put("metaJson", metaJson);
        }
        return queryParams;
    }
}