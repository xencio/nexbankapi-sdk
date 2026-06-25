package com.xencio.nextbankapi.sdk.v1.request;

import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankAccountBalanceSearchResponse;

/**
 * 账户余额查询请求对象
 * 对应接口：/api/v1/bs/dailyBalance
 */
public class NextBankAccountBalanceSearchRequest extends NextBankRequest<NextBankAccountBalanceSearchResponse> {
    
    private Integer pageNow = 1;
    private Integer pageSize = 10;
    private String accountNo;
    private String dateId;
    
    public NextBankAccountBalanceSearchRequest() {
        setApiPath("/api/v1/bs/dailyBalance");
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

    public String getDateId() {
        return dateId;
    }

    public void setDateId(String dateId) {
        this.dateId = dateId;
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
        if (dateId != null) {
            queryParams.put("dateId", dateId);
        }
        return queryParams;
    }
}