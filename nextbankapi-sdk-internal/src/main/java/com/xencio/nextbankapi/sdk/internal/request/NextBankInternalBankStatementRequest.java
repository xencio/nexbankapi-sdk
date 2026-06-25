package com.xencio.nextbankapi.sdk.internal.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalAccountBalanceResponse;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalBankStatementResponse;

import java.util.Locale;

public class NextBankInternalBankStatementRequest extends NextBankInternalRequest<NextBankInternalBankStatementResponse> {

    private String accountCode;
    private String accountName;
    private String accountType;
    private String currency;
    private String switchCode;
    private String storeIdentifiCode;
    private String channelConnectionId;
    private String accountEnglishName;
    private String branchCode;
    private String glSubCode;
    private String accountArea;

    public NextBankInternalBankStatementRequest() {
        setApiPath("/api/v1/internal/sdk/proxy");
        setRequestMethod("GET");
        setFunctionType("historyBalance");
        setHttpMethod("POST");
        setResponseClass(NextBankInternalBankStatementResponse.class);
    }

    @Override
    public String getRequestBody() {
        if(super.getQueryParams() != null && !super.getQueryParams().isEmpty()){
            JsonObject params = new JsonObject();
            params.addProperty("functionType", super.getFunctionType());
            params.addProperty("requestMethod", super.getRequestMethod());
            JsonObject requestBody = new JsonObject();
            for(String key : super.getQueryParams().keySet()){
                requestBody.addProperty(key, super.getQueryParams().get(key));
            }
            params.addProperty("requestBody", requestBody.toString());
            return params.toString();
        }
        if(super.getRequestBody() == null){
            JsonObject params = new JsonObject();
            params.addProperty("functionType", super.getFunctionType());
            params.addProperty("requestMethod", super.getRequestMethod());
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("accountCode", accountCode);
            requestBody.addProperty("accountName", accountName);
            requestBody.addProperty("accountType", accountType);
            requestBody.addProperty("currency", currency);
            requestBody.addProperty("switchCode", switchCode);
            requestBody.addProperty("storeIdentifiCode", storeIdentifiCode);
            requestBody.addProperty("channelConnectionId", channelConnectionId);
            requestBody.addProperty("accountEnglishName", accountEnglishName);
            requestBody.addProperty("branchCode", branchCode);
            requestBody.addProperty("glSubCode", glSubCode);
            requestBody.addProperty("accountArea", accountArea);
            params.addProperty("requestBody", requestBody.toString());
            return params.toString();
        }
        return super.getRequestBody();
    }
    
    // Getters and Setters
    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSwitchCode() {
        return switchCode;
    }

    public void setSwitchCode(String switchCode) {
        this.switchCode = switchCode;
    }

    public String getStoreIdentifiCode() {
        return storeIdentifiCode;
    }

    public void setStoreIdentifiCode(String storeIdentifiCode) {
        this.storeIdentifiCode = storeIdentifiCode;
    }

    public String getChannelConnectionId() {
        return channelConnectionId;
    }

    public void setChannelConnectionId(String channelConnectionId) {
        this.channelConnectionId = channelConnectionId;
    }

    public String getAccountEnglishName() {
        return accountEnglishName;
    }

    public void setAccountEnglishName(String accountEnglishName) {
        this.accountEnglishName = accountEnglishName;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getGlSubCode() {
        return glSubCode;
    }

    public void setGlSubCode(String glSubCode) {
        this.glSubCode = glSubCode;
    }

    public String getAccountArea() {
        return accountArea;
    }

    public void setAccountArea(String accountArea) {
        this.accountArea = accountArea;
    }
}