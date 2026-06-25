package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankBranchSearchResponse;

/**
 * 创建客户请求对象
 */
public class NextBankBranchSearchRequest extends NextBankRequest<NextBankBranchSearchResponse> {

    private String queryType;

    private String code;

    private String name;

    private String headName;

    private String headOfficeName;

    private String startUpdateTime;

    private String endUpdateTime;

    private Integer pageSize = 10;

    private Integer pageNow = 1;


    public NextBankBranchSearchRequest() {
        setApiPath("/api/v2/bank/searchBranch");
        setHttpMethod("GET");
        setResponseClass(NextBankBranchSearchResponse.class);
    }


    public String getQueryType() {
        return queryType;
    }

    public void setQueryType(String queryType) {
        this.queryType = queryType;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    public String getHeadOfficeName() {
        return headOfficeName;
    }

    public void setHeadOfficeName(String headOfficeName) {
        this.headOfficeName = headOfficeName;
    }

    public String getStartUpdateTime() {
        return startUpdateTime;
    }

    public void setStartUpdateTime(String startUpdateTime) {
        this.startUpdateTime = startUpdateTime;
    }

    public String getEndUpdateTime() {
        return endUpdateTime;
    }

    public void setEndUpdateTime(String endUpdateTime) {
        this.endUpdateTime = endUpdateTime;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNow() {
        return pageNow;
    }

    public void setPageNow(Integer pageNow) {
        this.pageNow = pageNow;
    }

    @Override
    public String getRequestBody() {
       return null;
    }

    @Override
    public NextBankRequest<NextBankBranchSearchResponse> addQueryParam(String key, String value) {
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
            queryParams.put("pageSize", "10");
        }
        if (queryType != null) {
            queryParams.put("queryType", queryType);
        }
        if (code != null) {
            queryParams.put("code", code);
        }
        if (name != null) {
            queryParams.put("name", name);
        }
        if (headName != null) {
            queryParams.put("headName", headName);
        }
        if (headOfficeName != null) {
            queryParams.put("headOfficeName", headOfficeName);
        }
        if (startUpdateTime != null) {
            queryParams.put("startUpdateTime", startUpdateTime);
        }
        if (endUpdateTime != null) {
            queryParams.put("endUpdateTime", endUpdateTime);
        }
        return queryParams;
    }
}