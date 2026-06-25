package com.xencio.nextbankapi.sdk.v1.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankBankStatementSearchResponse;

/**
 * 银行流水查询请求对象
 * 对应接口：/api/v1/bs/list
 */
public class NextBankBankStatementSearchRequest extends NextBankRequest<NextBankBankStatementSearchResponse> {
    
    private String dayFromId;
    private String dayToId;
    private String accountNo;
    private Integer pageNow = 1;
    private Integer pageSize = 10;

    public NextBankBankStatementSearchRequest() {
        setApiPath("/api/v1/bs/list");
        setHttpMethod("POST");
        setResponseClass(NextBankBankStatementSearchResponse.class);
    }

    public String getDayFromId() {
        return dayFromId;
    }

    public void setDayFromId(String dayFromId) {
        this.dayFromId = dayFromId;
    }

    public String getDayToId() {
        return dayToId;
    }

    public void setDayToId(String dayToId) {
        this.dayToId = dayToId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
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

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("dayFromId", dayFromId);
        params.addProperty("dayToId", dayToId);
        params.addProperty("accountNo", accountNo);
        params.addProperty("pageNow", pageNow);
        params.addProperty("pageSize", pageSize);
        return params.toString();
    }
}