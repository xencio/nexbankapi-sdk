package com.xencio.nextbankapi.sdk.v1.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCommonPayEncryptResponse;

/**
 * 通用支付API请求类(国密加密)
 * 对应接口：/api/v1/payment/commonPay
 */
public class NextBankCommonPayEncryptRequest extends NextBankRequest<NextBankCommonPayEncryptResponse> {

   private String sign;

   private String reqData;

    public NextBankCommonPayEncryptRequest() {
        setApiPath("/api/v1/payment/commonPay");
        setHttpMethod("POST");
        setResponseClass(NextBankCommonPayEncryptResponse.class);
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getReqData() {
        return reqData;
    }

    public void setReqData(String reqData) {
        this.reqData = reqData;
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("sign", sign);
        params.addProperty("reqData", reqData);
        return params.toString();
    }
}