package com.xencio.nextbankapi.sdk.internal.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalEbillQueryResponse;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalGenerateResponse;

import java.util.Locale;

public class NextBankInternalGenerateRequest extends NextBankInternalRequest<NextBankInternalGenerateResponse> {

    public NextBankInternalGenerateRequest() {
        setApiPath("/api/v1/internal/sdk/proxy");
        setRequestMethod("GET");
        setFunctionType("ebillGenerate");
        setHttpMethod("POST");
        setResponseClass(NextBankInternalGenerateResponse.class);
    }

    @Override
    public String getRequestBody() {
        if(super.getQueryParams() != null  && !super.getQueryParams().isEmpty()){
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