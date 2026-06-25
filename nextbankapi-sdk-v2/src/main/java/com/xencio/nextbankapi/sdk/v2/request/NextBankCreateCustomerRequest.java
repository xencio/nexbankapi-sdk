package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCreateCustomerResponse;

/**
 * 创建客户请求对象
 */
public class NextBankCreateCustomerRequest extends NextBankRequest<NextBankCreateCustomerResponse> {
    
    private String customerName;

    private String extraConfig;

    
    public NextBankCreateCustomerRequest() {
        setApiPath("/api/v2/customer/create");
        setHttpMethod("POST");
        setResponseClass(NextBankCreateCustomerResponse.class);
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setExtraConfig(String extraConfig) {
        this.extraConfig = extraConfig;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getExtraConfig() {
        return extraConfig;
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("customerName", customerName);
        params.addProperty("extraConfig", extraConfig);
        return params.toString();
    }
}