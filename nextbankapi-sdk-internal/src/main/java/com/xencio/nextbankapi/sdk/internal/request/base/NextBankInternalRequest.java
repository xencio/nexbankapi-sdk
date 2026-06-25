package com.xencio.nextbankapi.sdk.internal.request.base;

import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;

import java.util.HashMap;
import java.util.Map;

public class NextBankInternalRequest <T extends NextBankInternalResponse> {

    private String requestMethod;
    private String functionType;
    private String apiPath;
    private String httpMethod = "GET";
    private final Map<String, String> queryParams;
    private String requestBody;
    private Class<T> responseClass;
    private Map<String, String> header;

    public NextBankInternalRequest() { this.queryParams = new HashMap<>(); }

    public NextBankInternalRequest<T> setApiPath(String apiPath) { this.apiPath = apiPath; return this; }
    public NextBankInternalRequest<T> setRequestMethod(String requestMethod) { this.requestMethod = requestMethod; return this; }
    public NextBankInternalRequest<T> setFunctionType(String functionType) { this.functionType = functionType; return this; }
    public NextBankInternalRequest<T> setHttpMethod(String httpMethod) { this.httpMethod = httpMethod; return this; }
    public void setHeader(Map<String, String> header) { this.header = header;}
    public NextBankInternalRequest<T> addQueryParam(String key, String value) { this.queryParams.put(key, value); return this; }
    public NextBankInternalRequest<T> setRequestBody(String requestBody) { this.requestBody = requestBody; this.httpMethod = "POST"; return this; }
    public NextBankInternalRequest<T> setResponseClass(Class<T> responseClass) { this.responseClass = responseClass; return this; }

    public String getApiPath() { return apiPath; }
    public String getRequestMethod() { return requestMethod; }
    public String getFunctionType() { return functionType; }
    public String getHttpMethod() { return httpMethod; }
    public Map<String, String> getHeader() { return header; }
    public Map<String, String> getQueryParams() { return queryParams; }
    public String getRequestBody() { return requestBody; }
    public Class<T> getResponseClass() { return responseClass; }
}