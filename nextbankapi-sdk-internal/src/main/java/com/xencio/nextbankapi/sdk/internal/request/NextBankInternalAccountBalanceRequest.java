package com.xencio.nextbankapi.sdk.internal.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalAccountBalanceResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;

public class NextBankInternalAccountBalanceRequest  extends NextBankInternalRequest<NextBankInternalAccountBalanceResponse> {

    public NextBankInternalAccountBalanceRequest() {
        setApiPath("/api/v1/internal/sdk/proxy");
        setRequestMethod("GET");
        setFunctionType("accountBalance");
        setHttpMethod("POST");
        setResponseClass(NextBankInternalAccountBalanceResponse.class);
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
        return super.getRequestBody();
    }
}
