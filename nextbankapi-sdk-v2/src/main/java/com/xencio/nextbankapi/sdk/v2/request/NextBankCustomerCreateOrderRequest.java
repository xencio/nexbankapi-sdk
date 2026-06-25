package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCommonPayResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCustomerCreateOrderResponse;

/**
 * @author sunjinhang
 * @since 2026-06-01 15:16
 */
public class NextBankCustomerCreateOrderRequest extends NextBankRequest<NextBankCustomerCreateOrderResponse> {
    private Integer accountQuota;
    private Integer serviceEndDateId;
    private String orderType;

    public NextBankCustomerCreateOrderRequest() {
        setApiPath("/api/v2/customer/createOrder");
        setHttpMethod("POST");
        setResponseClass(NextBankCustomerCreateOrderResponse.class);
    }

    public Integer getAccountQuota() {
        return accountQuota;
    }

    public void setAccountQuota(Integer accountQuota) {
        this.accountQuota = accountQuota;
    }

    public Integer getServiceEndDateId() {
        return serviceEndDateId;
    }

    public void setServiceEndDateId(Integer serviceEndDateId) {
        this.serviceEndDateId = serviceEndDateId;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("accountQuota", accountQuota);
        params.addProperty("serviceEndDateId", serviceEndDateId);
        params.addProperty("orderType", orderType);
        return params.toString();
    }
}
