package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankBankStatementSearchResponse;

/**
 * 银行流水查询请求对象
 * 对应接口：/api/v2/bs/list
 */
public class NextBankBankStatementSearchRequest extends NextBankRequest<NextBankBankStatementSearchResponse> {
    
    private String fromDateId;
    private String toDateId;
    private String accountNo;

    private String fromUpdatedTime;
    private String toUpdatedTime;
    private Integer pageNow = 1;
    private Integer pageSize = 10;

    public NextBankBankStatementSearchRequest() {
        setApiPath("/api/v2/bs/list");
        setHttpMethod("POST");
        setResponseClass(NextBankBankStatementSearchResponse.class);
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

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getFromUpdatedTime() {
        return fromUpdatedTime;
    }

    public void setFromUpdatedTime(String fromUpdatedTime) {
        this.fromUpdatedTime = fromUpdatedTime;
    }

    public String getToUpdatedTime() {
        return toUpdatedTime;
    }

    public void setToUpdatedTime(String toUpdatedTime) {
        this.toUpdatedTime = toUpdatedTime;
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
        params.addProperty("fromDateId", fromDateId);
        params.addProperty("toDateId", toDateId);
        params.addProperty("accountNo", accountNo);
        params.addProperty("fromUpdatedTime",fromUpdatedTime);
        params.addProperty("toUpdatedTime",toUpdatedTime);
        params.addProperty("pageNow", pageNow);
        params.addProperty("pageSize", pageSize);
        return params.toString();
    }
}