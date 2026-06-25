package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankAccountBalanceSearchResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankQueryMatchedRelationResponse;

/**
 * 历史余额查询请求对象
 * 对应接口：/api/v2/ebill/queryMatchedRelation
 */
public class NextBankQueryMatchedRelationRequest extends NextBankRequest<NextBankQueryMatchedRelationResponse> {

    private Integer pageNow = 1;
    private Integer pageSize = 10;
    private String accountNo;
    private String accountingDateId;

    public NextBankQueryMatchedRelationRequest() {
        setApiPath("/api/v2/ebill/queryMatchedRelation");
        setHttpMethod("GET");
        setResponseClass(NextBankQueryMatchedRelationResponse.class);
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

    public String getAccountingDateId() {
        return accountingDateId;
    }

    public void setAccountingDateId(String accountingDateId) {
        this.accountingDateId = accountingDateId;
    }

    @Override
    public NextBankRequest<NextBankQueryMatchedRelationResponse> addQueryParam(String key, String value) {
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
        if (accountingDateId != null) {
            queryParams.put("accountingDateId", accountingDateId);
        }
        return queryParams;
    }
}