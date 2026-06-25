package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.model.NxbBankCBSAccount;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NxbBankCBSAccountSignResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;

import java.util.List;
import java.util.Objects;

public class NxbBankCBSAccountSignRequest extends NextBankRequest<NxbBankCBSAccountSignResponse> {

    private String configCode;

    private List<NxbBankCBSAccount> directAccounts;

    private Boolean directConnectFlag;

    public String getConfigCode() {
        return configCode;
    }

    public void setConfigCode(String configCode) {
        this.configCode = configCode;
    }

    public List<NxbBankCBSAccount> getDirectAccounts() {
        return directAccounts;
    }

    public void setDirectAccounts(List<NxbBankCBSAccount> directAccounts) {
        this.directAccounts = directAccounts;
    }

    public Boolean getDirectConnectFlag() {
        return directConnectFlag;
    }

    public void setDirectConnectFlag(Boolean directConnectFlag) {
        this.directConnectFlag = directConnectFlag;
    }

    public NxbBankCBSAccountSignRequest() {
        setApiPath("/api/v2/sign/account/cbs");
        setHttpMethod("POST");
        setResponseClass(NxbBankCBSAccountSignResponse.class);
    }

    @Override
    public String getRequestBody() {
        if(super.getRequestBody() != null && !Objects.equals(super.getRequestBody(), "")){
            return super.getRequestBody();
        }else{
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("configCode", configCode);
            requestBody.add("directAccounts", GsonUtil.toJsonTree(directAccounts));
            requestBody.addProperty("directConnectFlag", directConnectFlag);
            return requestBody.toString();
        }
    }
}
