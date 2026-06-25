package com.xencio.nextbankapi.sdk.internal;

import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import okhttp3.*;

import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;
import com.xencio.nextbankapi.sdk.internal.exception.InternalApiException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * NextBank Internal API Client
 * 实现请求透传功能，即根据请求地址转发请求
 */
public class NextBankInternalApiClient {
    
    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalApiClient.class);
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    
    private final NextBankInternalApiConfig config;
    private final OkHttpClient httpClient;

    public NextBankInternalApiClient(NextBankInternalApiConfig config) {
        this.config = config;
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(config.getTimeout())
                .readTimeout(config.getTimeout())
                .writeTimeout(config.getTimeout())
                .followRedirects(true)
                .followSslRedirects(true)
                .retryOnConnectionFailure(false)
                .build();
        logger.debug("NextBankInternalApiClient initialized with base URL: {}", config.getBaseUrl());
    }
    
    /**
     * 执行API请求
     * @param request API请求对象
     * @return 封装的HTTP响应对象
     * @throws InternalApiException API调用异常
     */
    public <T extends NextBankInternalResponse> T execute(NextBankInternalRequest<T> request) throws InternalApiException {
        logger.debug("Executing API request to path: {}, method: {}", request.getApiPath(), request.getHttpMethod());
        String responseString;
        try {
            if ("POST".equalsIgnoreCase(request.getHttpMethod())) {
                responseString = post(request.getApiPath(), request.getRequestBody(), request.getHeader());
            } else {
                responseString = get(request.getApiPath(), request.getQueryParams(), request.getHeader());
            }
        } catch (Exception e) {
            logger.error("API call failed: {}", e.getMessage(), e);
            throw new InternalApiException("API call failed: " + e.getMessage(), e);
        }
        try{
            T response = GsonUtil.fromJson(responseString, request.getResponseClass());
            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
            return response;
        }catch (Exception e){
            logger.error("Failed to parse JSON response: {}", e.getMessage(), e);
            throw new InternalApiException("JSON parse failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * 执行GET请求透传
     * @param path 请求路径
     * @param query 查询参数
     * @param headers 请求头
     * @return 封装的HTTP响应对象
     * @throws InternalApiException API调用异常
     */
    public String get(String path, Map<String, String> query, Map<String, String> headers) throws InternalApiException {
        try {
            String url = buildUrl(path, query);
            logger.debug("Executing GET request to URL: {}", url);

            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, headers);
            Request request = requestBuilder.build();

            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);


                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP GET request failed with status code: {}, URL: {}", statusCode, url);
                    throw new InternalApiException("HTTP GET request failed with status " + statusCode, url, null, statusCode, responseBody);
                }

                String responseString = response.body() != null ? response.body().string() : null;
                logger.debug("Successfully executed GET request, response length: {}", responseString != null ? responseString.length() : 0);
                return responseString;
            }
        } catch (InternalApiException e) {
            // 重新抛出已有的InternalApiException
            logger.error("API exception occurred during GET request: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during GET request: {}", e.getMessage(), e);
            throw new InternalApiException("HTTP GET request failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * 执行POST请求透传
     * @param path 请求路径
     * @param jsonBody JSON请求体
     * @param headers 请求头
     * @return 封装的HTTP响应对象
     * @throws InternalApiException API调用异常
     */
    public String post(String path, String jsonBody, Map<String, String> headers) throws InternalApiException {
        try {
            String url = buildUrl(path, null);
            logger.debug("Executing POST request to URL: {}, body length: {}", url, jsonBody != null ? jsonBody.length() : 0);

            RequestBody requestBody = jsonBody != null ? RequestBody.create(jsonBody, JSON) : RequestBody.create("", JSON);
            Request.Builder requestBuilder = new Request.Builder()
                    .url(url)
                    .post(requestBody);

            applyHeaders(requestBuilder, headers);
            Request request = requestBuilder.build();

            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP POST request failed with status code: {}, URL: {}", statusCode, url);
                    throw new InternalApiException("HTTP POST request failed with status " + statusCode, url, jsonBody, statusCode, responseBody);
                }

                String responseString = response.body() != null ? response.body().string() : null;
                logger.debug("Successfully executed POST request, response length: {}", responseString != null ? responseString.length() : 0);
                return responseString;
            }
        } catch (InternalApiException e) {
            // 重新抛出已有的InternalApiException
            logger.error("API exception occurred during POST request: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during POST request: {}", e.getMessage(), e);
            throw new InternalApiException("HTTP POST request failed: " + e.getMessage(), e);
        }
    }


    
    /**
     * 应用请求头
     * @param request 请求构建器
     * @param headers 请求头
     */
    private void applyHeaders(Request.Builder request, Map<String, String> headers) {
        // 应用Xencio特定头
        if (config.getApiKey() != null && !config.getApiKey().isEmpty()) {
            request.addHeader("x-app-secret", config.getApiKey());
            logger.debug("Applied x-app-secret header");
        }
        if (config.getAppId() != null && !config.getAppId().isEmpty()) {
            request.addHeader("x-app-id", config.getAppId());
            logger.debug("Applied x-app-id header");
        }
        // 应用自定义头
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                request.addHeader(entry.getKey(), entry.getValue());
                logger.debug("Applied custom header: {}", entry.getKey());
            }
        }
    }
    
    /**
     * 构建完整URL
     * @param path 路径
     * @param query 查询参数
     * @return 完整URL
     */
    private String buildUrl(String path, Map<String, String> query) {
        StringBuilder sb = new StringBuilder();
        String base = config.getBaseUrl();
        if (base.endsWith("/")) { 
            base = base.substring(0, base.length() - 1); 
        }
        if (path.startsWith("/")) { 
            path = path.substring(1); 
        }
        sb.append(base).append('/').append(path);
        
        if (query != null && !query.isEmpty()) {
            sb.append('?');
            boolean first = true;
            for (Map.Entry<String, String> e : query.entrySet()) {
                if (!first) sb.append('&');
                sb.append(encode(e.getKey())).append('=').append(encode(e.getValue()));
                first = false;
            }
        }
        return sb.toString();
    }
    
    /**
     * URL编码
     * @param s 字符串
     * @return 编码后的字符串
     */
    private String encode(String s) {
        try {
            return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            return s;
        }
    }
    
    // Getter methods
    public NextBankInternalApiConfig getConfig() {
        return config;
    }
    
    public OkHttpClient getHttpClient() {
        return httpClient;
    }
}