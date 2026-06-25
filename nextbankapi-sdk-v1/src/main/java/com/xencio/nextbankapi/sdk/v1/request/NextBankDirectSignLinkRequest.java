package com.xencio.nextbankapi.sdk.v1.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.model.NextBankAccountConfig;
import com.xencio.nextbankapi.sdk.v1.response.NextBankDirectSignLinkResponse;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v1.util.GsonUtil;

import java.util.List;
import java.util.Objects;

/**
 * 获取直连签约链接请求对象
 */
public class NextBankDirectSignLinkRequest extends NextBankRequest<NextBankDirectSignLinkResponse> {
    private String groupName;

    private List<String> enterpriseNames;

    private List<NextBankAccountConfig> accounts;

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public List<String> getEnterpriseNames() {
        return enterpriseNames;
    }

    public void setEnterpriseNames(List<String> enterpriseNames) {
        this.enterpriseNames = enterpriseNames;
    }

    public List<NextBankAccountConfig> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<NextBankAccountConfig> accounts) {
        this.accounts = accounts;
    }

    public NextBankDirectSignLinkRequest() {
        setApiPath("/api/v1/sign/generateLink");
        setHttpMethod("POST");
        setResponseClass(NextBankDirectSignLinkResponse.class);
    }
    
    @Override
    public String getRequestBody() {
        if(super.getRequestBody() != null && !Objects.equals(super.getRequestBody(), "")){
            return super.getRequestBody();
        }else{
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("groupName", groupName);
            requestBody.add("enterpriseNames", GsonUtil.toJsonTree(enterpriseNames));
            requestBody.add("accounts", GsonUtil.toJsonTree(accounts));
            return requestBody.toString();
        }
    }
}