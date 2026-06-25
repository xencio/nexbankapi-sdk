package com.xencio.nextbankapi.sdk.v1.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCreateCustomerResponse;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;

/**
 * 创建客户请求对象
 */
public class NextBankCreateCustomerRequest extends NextBankRequest<NextBankCreateCustomerResponse> {
    
    private String customerName;
    
    public NextBankCreateCustomerRequest() {
        setApiPath("/api/v1/customer/create");
        setHttpMethod("POST");
        setResponseClass(NextBankCreateCustomerResponse.class);
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("customerName", customerName);
        return params.toString();
    }
}