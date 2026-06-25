package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankAccountUpdateResponse;

/**
 * 签约账户更新请求类
 */
public class NextBankAccountUpdateRequest extends NextBankRequest<NextBankAccountUpdateResponse> {

    private String accountNo;
    private String accountName;
    private String uuid;

    public NextBankAccountUpdateRequest() {
        setApiPath("/api/v2/bankaccount/update");
        setHttpMethod("POST");
        setResponseClass(NextBankAccountUpdateResponse.class);
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("accountNo", accountNo);
        params.addProperty("accountName", accountName);
        params.addProperty("uuid", uuid);
        return params.toString();
    }
    

}