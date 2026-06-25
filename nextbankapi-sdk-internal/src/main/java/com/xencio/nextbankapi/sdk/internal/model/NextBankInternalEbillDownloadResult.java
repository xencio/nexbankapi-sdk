package com.xencio.nextbankapi.sdk.internal.model;

import com.google.gson.JsonObject;

import java.util.Map;

public class NextBankInternalEbillDownloadResult {
     private String message;

     private JsonObject responseBody;

     private Map<String,String> header;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public JsonObject getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(JsonObject responseBody) {
        this.responseBody = responseBody;
    }

    public Map<String, String> getHeader() {
        return header;
    }

    public void setHeader(Map<String, String> header) {
        this.header = header;
    }
}