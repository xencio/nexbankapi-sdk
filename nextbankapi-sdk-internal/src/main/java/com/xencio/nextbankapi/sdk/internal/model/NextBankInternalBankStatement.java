package com.xencio.nextbankapi.sdk.internal.model;

import com.google.gson.JsonObject;

import java.util.Map;

public class NextBankInternalBankStatement {
     private String message;

     private String responseBody;

     private Map<String,String> header;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public Map<String, String> getHeader() {
        return header;
    }

    public void setHeader(Map<String, String> header) {
        this.header = header;
    }
}