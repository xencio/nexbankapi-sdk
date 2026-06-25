package com.xencio.nextbankapi.sdk.internal.response.base;

import java.util.Map;
import java.util.HashMap;

/**
 * HTTP响应包装类，包含响应体和响应头
 */
public class NextBankInternalResponse {
    private String code;
    private String status;
    private String message;
    private boolean successResponse;
    private String realJsonModel;

    public NextBankInternalResponse() {

    }



    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isSuccessResponse() {
        return successResponse;
    }

    public void setSuccessResponse(boolean successResponse) {
        this.successResponse = successResponse;
    }

    public String getRealJsonModel() {
        return realJsonModel;
    }

    public void setRealJsonModel(String realJsonModel) {
        this.realJsonModel = realJsonModel;
    }
}