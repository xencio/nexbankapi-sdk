package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankCommonPayEncryptResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * 通用支付API响应类(国密加密)
 * 对应接口：/api/v2/payment/commonPay
 */
public class NextBankCommonPayEncryptResponse extends NextBankResponse {

    private NextBankCommonPayEncryptResult responseBody;
    private Map<String, String> headers;

    public NextBankCommonPayEncryptResponse() {
        this.headers = new HashMap<>();
    }

    public NextBankCommonPayEncryptResponse(NextBankCommonPayEncryptResult responseBody, Map<String, String> headers) {
        this.responseBody = responseBody;
        this.headers = headers != null ? headers : new HashMap<>();
    }

    public NextBankCommonPayEncryptResult getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(NextBankCommonPayEncryptResult responseBody) {
        this.responseBody = responseBody;
    }


    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }
}