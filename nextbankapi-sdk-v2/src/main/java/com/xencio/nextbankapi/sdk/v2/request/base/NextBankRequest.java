package com.xencio.nextbankapi.sdk.v2.request.base;

import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * NextBank API请求基类
 */
public class NextBankRequest<T extends NextBankResponse> {

    private String apiPath;
    private String httpMethod = "GET";
    private final Map<String, String> queryParams;
    private String requestBody;
    private Class<T> responseClass;
    private Map<String, String> header;

    public NextBankRequest() { this.queryParams = new HashMap<>(); }

    public NextBankRequest<T> setApiPath(String apiPath) { this.apiPath = apiPath; return this; }
    public NextBankRequest<T> setHttpMethod(String httpMethod) { this.httpMethod = httpMethod; return this; }
    public void setHeader(Map<String, String> header) { this.header = header;}
    public NextBankRequest<T> addQueryParam(String key, String value) { this.queryParams.put(key, value); return this; }
    public NextBankRequest<T> setRequestBody(String requestBody) { this.requestBody = requestBody; this.httpMethod = "POST"; return this; }
    public NextBankRequest<T> setResponseClass(Class<T> responseClass) { this.responseClass = responseClass; return this; }

    public String getApiPath() { return apiPath; }
    public String getHttpMethod() { return httpMethod; }
    public Map<String, String> getHeader() { return header; }
    public Map<String, String> getQueryParams() { return queryParams; }
    public String getRequestBody() { return requestBody; }
    public Class<T> getResponseClass() { return responseClass; }
}