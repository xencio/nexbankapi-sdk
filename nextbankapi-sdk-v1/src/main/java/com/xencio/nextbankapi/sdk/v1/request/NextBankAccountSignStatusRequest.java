package com.xencio.nextbankapi.sdk.v1.request;

import com.xencio.nextbankapi.sdk.v1.response.NextBankAccountSignStatusResponse;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;

/**
 * 获取账户签约状态请求对象
 */
public class NextBankAccountSignStatusRequest extends NextBankRequest<NextBankAccountSignStatusResponse> {
    
    private String accountNo;
    private String bank;
    private Integer pageNow = 1;
    private Integer pageSize = 10;
    
    public NextBankAccountSignStatusRequest() {
        setApiPath("/api/v1/sign/account/detail");
        setHttpMethod("GET");
        setResponseClass(NextBankAccountSignStatusResponse.class);
    }
    
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }
    
    public void setBank(String bank) {
        this.bank = bank;
    }
    
    public void setPageNow(Integer pageNow) {
        this.pageNow = pageNow;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankAccountSignStatusResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (accountNo != null) {
            queryParams.put("accountNo", accountNo);
        }
        if (bank != null) {
            queryParams.put("bank", bank);
        }
        if (pageNow != null) {
            queryParams.put("pageNow", pageNow.toString());
        } else {
            queryParams.put("pageNow", "1");
        }
        if (pageSize != null) {
            queryParams.put("pageSize", pageSize.toString());
        } else {
            queryParams.put("pageSize", "10");
        }
        return queryParams;
    }
}