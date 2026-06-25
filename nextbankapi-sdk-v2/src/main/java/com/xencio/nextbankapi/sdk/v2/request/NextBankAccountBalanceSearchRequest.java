package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankAccountBalanceSearchResponse;

/**
 * 历史余额查询请求对象
 * 对应接口：/api/v2/balance/history
 */
public class NextBankAccountBalanceSearchRequest extends NextBankRequest<NextBankAccountBalanceSearchResponse> {
    
    private Integer pageNow = 1;
    private Integer pageSize = 10;
    private String accountNo;
    private String fromDateId;
    private String toDateId;
    private String currency;
    
    public NextBankAccountBalanceSearchRequest() {
        setApiPath("/api/v2/balance/history");
        setHttpMethod("GET");
        setResponseClass(NextBankAccountBalanceSearchResponse.class);
    }

    public Integer getPageNow() {
        return pageNow;
    }

    public void setPageNow(Integer pageNow) {
        this.pageNow = pageNow;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getFromDateId() {
        return fromDateId;
    }

    public void setFromDateId(String fromDateId) {
        this.fromDateId = fromDateId;
    }

    public String getToDateId() {
        return toDateId;
    }

    public void setToDateId(String toDateId) {
        this.toDateId = toDateId;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankAccountBalanceSearchResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (pageNow != null) {
            queryParams.put("pageNow", String.valueOf(pageNow));
        } else {
            queryParams.put("pageNow", "1");
        }
        if (pageSize != null) {
            queryParams.put("pageSize", String.valueOf(pageSize));
        } else {
            queryParams.put("pageSize", "20");
        }
        if (accountNo != null) {
            queryParams.put("accountNo", accountNo);
        }
        if (fromDateId != null) {
            queryParams.put("fromDateId", fromDateId);
        }
        if (toDateId != null) {
            queryParams.put("toDateId", toDateId);
        }
        if (currency != null) {
            queryParams.put("currency", currency);
        }
        return queryParams;
    }
}