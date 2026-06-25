package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.model.NextBankAccountConfig;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankDirectSignLinkResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;

import java.util.List;
import java.util.Objects;

/**
 * 获取直连签约链接请求对象
 */
public class NextBankDirectSignLinkRequest extends NextBankRequest<NextBankDirectSignLinkResponse> {
    private String groupName;

    private List<String> enterpriseNames;

    private List<NextBankAccountConfig> accounts;

    private Integer receiptDays;

    private Integer statementDays;

    private String redirect;

    private String extraConfig;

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

    public Integer getReceiptDays() {
        return receiptDays;
    }

    public void setReceiptDays(Integer receiptDays) {
        this.receiptDays = receiptDays;
    }

    public Integer getStatementDays() {
        return statementDays;
    }

    public void setStatementDays(Integer statementDays) {
        this.statementDays = statementDays;
    }

    public String getRedirect() {
        return redirect;
    }

    public void setRedirect(String redirect) {
        this.redirect = redirect;
    }

    public String getExtraConfig() {
        return extraConfig;
    }

    public void setExtraConfig(String extraConfig) {
        this.extraConfig = extraConfig;
    }

    public NextBankDirectSignLinkRequest() {
        setApiPath("/api/v2/sign/generateLink");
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
            requestBody.add("extraConfig", GsonUtil.toJsonTree(extraConfig));
            requestBody.addProperty("receiptDays", receiptDays);
            requestBody.addProperty("statementDays", statementDays);
            return requestBody.toString();
        }
    }
}