package com.xencio.nextbankapi.sdk.v2;

import cn.hutool.core.util.StrUtil;
import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankMonthStatementZipDownloadRequest;
import com.xencio.nextbankapi.sdk.v2.request.NextBankReceiptDownloadNewRequest;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankMonthStatementZipDownloadResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadNewResponse;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class NextBankApiClient {
    private static final Logger logger = LoggerFactory.getLogger(NextBankApiClient.class);
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    
    private final NextBankApiConfig config;
    private final OkHttpClient httpClient;

    public NextBankApiClient(NextBankApiConfig config) {
        this.config = config;
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(config.getTimeout())
                .readTimeout(config.getTimeout())
                .writeTimeout(config.getTimeout())
                .followRedirects(true)
                .followSslRedirects(true)
                .retryOnConnectionFailure(false)
                .build();
        logger.debug("NextBankApiClient initialized with base URL: {}", config.getBaseUrl());
    }

    public String get(String path, Map<String, String> query, Map<String, String> header) throws ApiException {
        try {
            String url = buildUrl(path, query);
            logger.debug("Executing GET request to URL: {}", url);
            
            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, header, false);
            Request request = requestBuilder.build();
            
            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                
                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP GET request failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("HTTP GET request failed with status " + statusCode, url, null, statusCode, responseBody);
                }
                
                String responseString = response.body() != null ? response.body().string() : null;
                logger.debug("Successfully executed GET request, response length: {}", responseString != null ? responseString.length() : 0);
                return responseString;
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.error("API exception occurred during GET request: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during GET request: {}", e.getMessage(), e);
            throw new ApiException("HTTP GET request failed: " + e.getMessage(), e);
        }
    }

    public String getWithHeaders(String path, Map<String, String> query, Map<String, String> header) throws ApiException {
        try {
            String url = buildUrl(path, query);
            logger.debug("Executing GET request with headers to URL: {}", url);
            
            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, header, false);
            Request request = requestBuilder.build();
            
            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                
                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP GET request with headers failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("HTTP GET request failed with status " + statusCode, url, null, statusCode, responseBody);
                }
                
                // 获取响应体
                String responseBody = response.body() != null ? response.body().string() : null;
                
                // 获取响应头
                Map<String, String> responseHeaders = new java.util.HashMap<>();
                for (String name : response.headers().names()) {
                    if ("xencio-key".equalsIgnoreCase(name)) {
                        responseHeaders.put(name, response.header(name));
                    }
                }
                
                JsonObject responseJson = new JsonObject();
                responseJson.add("responseBody", GsonUtil.fromJsonToJsonObject(responseBody));
                JsonObject headersJson = new JsonObject();
                for (Map.Entry<String, String> entry : responseHeaders.entrySet()) {
                    headersJson.addProperty(entry.getKey(), entry.getValue());
                }
                responseJson.add("headers", headersJson);
                
                String responseString = GsonUtil.toJson(responseJson);
                logger.debug("Successfully executed GET request with headers, response length: {}", responseString.length());
                return responseString;
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.error("API exception occurred during GET request with headers: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during GET request with headers: {}", e.getMessage(), e);
            throw new ApiException("HTTP GET request failed: " + e.getMessage(), e);
        }
    }

    public String post(String path, String jsonBody, Map<String, String> header) throws ApiException {
        try {
            String url = buildUrl(path, null);
            logger.debug("Executing POST request to URL: {}, body length: {}", url, jsonBody != null ? jsonBody.length() : 0);
            
            RequestBody requestBody = jsonBody != null ? RequestBody.create(jsonBody, JSON) : RequestBody.create("", JSON);
            Request.Builder requestBuilder = new Request.Builder()
                    .url(url)
                    .post(requestBody);
            
            applyHeaders(requestBuilder, header, false);
            Request request = requestBuilder.build();
            
            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                
                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP POST request failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("HTTP POST request failed with status " + statusCode, url, jsonBody, statusCode, responseBody);
                }
                
                String responseString = response.body() != null ? response.body().string() : null;
                logger.debug("Successfully executed POST request, response length: {}", responseString != null ? responseString.length() : 0);
                return responseString;
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.error("API exception occurred during POST request: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during POST request: {}", e.getMessage(), e);
            throw new ApiException("HTTP POST request failed: " + e.getMessage(), e);
        }
    }

    public String postWithHeaders(String path, String jsonBody, Map<String, String> header) throws ApiException {
        try {
            String url = buildUrl(path, null);
            logger.debug("Executing POST request with headers to URL: {}, body length: {}", url, jsonBody != null ? jsonBody.length() : 0);
            
            RequestBody requestBody = jsonBody != null ? RequestBody.create(jsonBody, JSON) : RequestBody.create("", JSON);
            Request.Builder requestBuilder = new Request.Builder()
                    .url(url)
                    .post(requestBody);
            
            applyHeaders(requestBuilder, header, true);
            Request request = requestBuilder.build();
            
            try (Response response = httpClient.newCall(request).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                
                if (statusCode >= 400) {
                    String responseBody = response.body() != null ? response.body().string() : null;
                    logger.warn("HTTP POST request with headers failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("HTTP POST request failed with status " + statusCode, url, jsonBody, statusCode, responseBody);
                }
                
                // 获取响应体
                String responseBody = response.body() != null ? response.body().string() : null;
                
                // 获取响应头
                Map<String, String> responseHeaders = new java.util.HashMap<>();
                for (String name : response.headers().names()) {
                    responseHeaders.put(name, response.header(name));
                }
                
                JsonObject responseJson = new JsonObject();
                responseJson.add("responseBody", GsonUtil.fromJsonToJsonObject(responseBody));
                JsonObject headersJson = new JsonObject();
                for (Map.Entry<String, String> entry : responseHeaders.entrySet()) {
                    headersJson.addProperty(entry.getKey(), entry.getValue());
                }
                responseJson.add("headers", headersJson);
                
                String responseString = GsonUtil.toJson(responseJson);
                logger.debug("Successfully executed POST request with headers, response length: {}", responseString.length());
                return responseString;
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.error("API exception occurred during POST request with headers: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during POST request with headers: {}", e.getMessage(), e);
            throw new ApiException("HTTP POST request failed: " + e.getMessage(), e);
        }
    }

    public <T extends NextBankResponse> T execute(NextBankRequest<T> request) throws ApiException {
        logger.debug("Executing API request to path: {}, method: {}", request.getApiPath(), request.getHttpMethod());
        String responseString;
        if ("POST".equalsIgnoreCase(request.getHttpMethod())) {
            if(request.getHeader() == null || request.getHeader().isEmpty() || request.getHeader().get("xencio-key") == null){
                responseString = post(request.getApiPath(), request.getRequestBody(), request.getHeader());
            }else{
                responseString = postWithHeaders(request.getApiPath(), request.getRequestBody(), request.getHeader());
            }

        } else {
            if(request.getHeader() == null || request.getHeader().isEmpty() || request.getHeader().get("xencio-key") == null){
                responseString = get(request.getApiPath(), request.getQueryParams(), request.getHeader());
            }else{
                responseString = getWithHeaders(request.getApiPath(), request.getQueryParams(), request.getHeader());
            }
        }
        try{
            T response = GsonUtil.fromJson(responseString, request.getResponseClass());
            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
            return response;
        }catch (Exception e){
            logger.error("Failed to parse JSON response: {}", e.getMessage(), e);
            throw new ApiException("JSON parse failed: " + e.getMessage(), e);
        }

    }

    private void applyHeaders(Request.Builder request, Map<String, String> header, boolean isPost) {
        logger.debug("Applying headers to request");
        
        if (isPost) {
            request.addHeader("Content-Type", "application/json");
        }
        
        if (config.getApiKey() != null && !config.getApiKey().isEmpty()) {
            request.addHeader("x-app-secret", config.getApiKey());
            logger.debug("Applied x-app-secret header");
        }
        if (config.getAppId() != null && !config.getAppId().isEmpty()) {
            request.addHeader("x-app-id", config.getAppId());
            logger.debug("Applied x-app-id header");
        }
        if (header != null) {
            for (Map.Entry<String, String> entry : header.entrySet()) {
                request.addHeader(entry.getKey(), entry.getValue());
                logger.debug("Applied custom header: {}", entry.getKey());
            }
        }
    }

    private String buildUrl(String path, Map<String, String> query) {
        StringBuilder sb = new StringBuilder();
        String base = config.getBaseUrl();
        if (base.endsWith("/")) { base = base.substring(0, base.length() - 1); }
        if (path.startsWith("/")) { path = path.substring(1); }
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

    private String encode(String s) {
        try {
            return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            return s;
        }
    }

    /**
     * 下载文件
     * @param request 下载请求
     * @param filePath 保存文件路径
     * @throws ApiException API异常
     * @throws IOException IO异常
     */
    public String downloadFile(NextBankRequest<?> request, String filePath) throws ApiException, IOException {
        String filename = "";
        if (!"GET".equalsIgnoreCase(request.getHttpMethod())) {
            logger.warn("File download only supports GET method, but received: {}", request.getHttpMethod());
            throw new ApiException("File download only supports GET method");
        }
        try {
            String url = buildUrl(request.getApiPath(), request.getQueryParams());
            logger.debug("Downloading file from URL: {} to path: {}", url, filePath);
            
            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, request.getHeader(), false);
            Request okRequest = requestBuilder.build();
            
            try (Response response = httpClient.newCall(okRequest).execute()) {
                // 如果response的header的content-type是application/json，则解析json内容
                if (response.header("Content-Type") != null && response.header("Content-Type").equalsIgnoreCase("application/json")) {
                    String jsonBody = response.body() != null ? response.body().string() : null;
                    logger.warn("download file failed, receive json response:{}, url:{}", jsonBody, url);
                    throw new ApiException("receive json content type:{}", jsonBody);
                } else if (response.header("Content-Type") != null && response.header("Content-Type").equalsIgnoreCase("application/x-download")) {
                    if (response.body() != null) {
                        // 从header中获取文件名
                        // 保存到filePath+filename路径下
                        String disposition = response.header("Content-Disposition");
                        if (StrUtil.isNotBlank(disposition)) {
                            filename = disposition.substring(disposition.indexOf("filename=") + 9);
                            filename = filename.replace("\"", "");
                        }
                        // 文件名为空时抛出异常
                        if (StrUtil.isBlank(filename)) {
                            logger.warn("blank filename from content-disposition:{}", disposition);
                            throw new ApiException("empty filename from header");
                        }
                        filePath = filePath + filename;
                        try (InputStream inputStream = response.body().byteStream();
                             FileOutputStream outputStream = new FileOutputStream(filePath)) {
                            byte[] buffer = new byte[4096];
                            int bytesRead;
                            int totalBytes = 0;
                            while ((bytesRead = inputStream.read(buffer)) != -1) {
                                outputStream.write(buffer, 0, bytesRead);
                                totalBytes += bytesRead;
                            }
                            logger.debug("Successfully downloaded file, total bytes: {}", totalBytes);
                        }
                    } else {
                        logger.warn("Empty response body when downloading file");
                        throw new ApiException("Empty response body");
                    }
                } else {
                    logger.warn("receive unexpected content type:{}", response.header("Content-Type"));
                    throw new ApiException("unexpected content type");
                }
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.warn("API exception occurred during file download: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during file download: {}", e.getMessage(), e);
            throw new ApiException("File download failed: " + e.getMessage(), e);
        }
        return filename;
    }


    /**
     * 下载回单压缩文件，返回流式数据
     * @param request 下载请求
     * @return 下载结果
     * @throws ApiException API异常
     * @throws IOException IO异常
     */
    public NextBankReceiptDownloadNewResponse downloadFile(NextBankReceiptDownloadNewRequest request) throws ApiException, IOException {
        if (!"GET".equalsIgnoreCase(request.getHttpMethod())) {
            logger.warn("File download only supports GET method, but received: {}", request.getHttpMethod());
            throw new ApiException("File download only supports GET method");
        }
        try {
            String url = buildUrl(request.getApiPath(), request.getQueryParams());
            logger.debug("Downloading file as stream from URL: {} ", url);

            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, request.getHeader(), false);
            Request okRequest = requestBuilder.build();

            try (Response response = httpClient.newCall(okRequest).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                String responseString;
                if (statusCode >= 400) {
                    responseString = response.body() != null ? response.body().string() : null;
                    logger.warn("File download failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("File download failed with status " + statusCode, url, null, statusCode, responseString);
                }

                if (response.body() != null) {
                    // 检查响应类型
                    String contentType = response.headers().get("Content-Type");

                    if (contentType.startsWith("application/x-download")) {
                        // 文件流转base64字符串后返回
                        byte[] fileBytes = response.body().bytes();
                        try {
                            NextBankReceiptDownloadNewResponse res = new NextBankReceiptDownloadNewResponse();
                            res.setFileBytes(fileBytes);
                            res.setSuccessResponse(true);
                            res.setCode("200");
                            res.setStatus("200");
                            res.setMessage("Success");
                            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
                            return res;
                        } catch (Exception e){
                            logger.warn("Failed to parse File response: {}", e.getMessage());
                            throw new ApiException("File download failed: " + e.getMessage(), e);
                        }
                    } else if (contentType.startsWith("application/json")) {
                        responseString = response.body().string();
                        try {
                            NextBankReceiptDownloadNewResponse res = GsonUtil.fromJson(responseString, request.getResponseClass());
                            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
                            return res;
                        } catch (Exception e) {
                            logger.warn("Failed to parse JSON response: {}", responseString);
                            throw new ApiException("File download failed: " + e.getMessage(), e);
                        }
                    } else {
                        logger.warn("Unexpected response content type: {}", contentType);
                        throw new ApiException("Unexpected response content type");
                    }
                } else {
                    logger.warn("Empty response body when downloading file");
                    throw new ApiException("Empty response body");
                }
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.warn("API exception occurred during file download: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during file download: {}", e.getMessage(), e);
            throw new ApiException("File download failed: " + e.getMessage(), e);
        }
    }/**
     * 下载月对账单压缩文件，返回流式数据
     * @param request 下载请求
     * @return 下载结果
     * @throws ApiException API异常
     * @throws IOException IO异常
     */
    public NextBankMonthStatementZipDownloadResponse downloadFile(NextBankMonthStatementZipDownloadRequest request) throws ApiException, IOException {
        if (!"GET".equalsIgnoreCase(request.getHttpMethod())) {
            logger.warn("File download only supports GET method, but received: {}", request.getHttpMethod());
            throw new ApiException("File download only supports GET method");
        }
        try {
            String url = buildUrl(request.getApiPath(), request.getQueryParams());
            logger.debug("Downloading file as stream from URL: {} ", url);

            Request.Builder requestBuilder = new Request.Builder().url(url);
            applyHeaders(requestBuilder, request.getHeader(), false);
            Request okRequest = requestBuilder.build();

            try (Response response = httpClient.newCall(okRequest).execute()) {
                // 检查响应状态码
                int statusCode = response.code();
                logger.debug("Received response with status code: {}", statusCode);
                String responseString;
                if (statusCode >= 400) {
                    responseString = response.body() != null ? response.body().string() : null;
                    logger.warn("File download failed with status code: {}, URL: {}", statusCode, url);
                    throw new ApiException("File download failed with status " + statusCode, url, null, statusCode, responseString);
                }

                if (response.body() != null) {
                    // 检查响应类型
                    String contentType = response.headers().get("Content-Type");

                    if (contentType.startsWith("application/x-download")) {
                        // 文件流转base64字符串后返回
                        byte[] fileBytes = response.body().bytes();
                        try {
                            NextBankMonthStatementZipDownloadResponse res = new NextBankMonthStatementZipDownloadResponse();
                            res.setFileBytes(fileBytes);
                            res.setSuccessResponse(true);
                            res.setCode("200");
                            res.setStatus("200");
                            res.setMessage("Success");
                            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
                            return res;
                        } catch (Exception e){
                            logger.warn("Failed to parse File response: {}", e.getMessage());
                            throw new ApiException("File download failed: " + e.getMessage(), e);
                        }
                    } else if (contentType.startsWith("application/json")) {
                        responseString = response.body().string();
                        try {
                            NextBankMonthStatementZipDownloadResponse res = GsonUtil.fromJson(responseString, request.getResponseClass());
                            logger.debug("Successfully parsed response to type: {}", request.getResponseClass().getSimpleName());
                            return res;
                        } catch (Exception e) {
                            logger.warn("Failed to parse JSON response: {}", responseString);
                            throw new ApiException("File download failed: " + e.getMessage(), e);
                        }
                    } else {
                        logger.warn("Unexpected response content type: {}", contentType);
                        throw new ApiException("Unexpected response content type");
                    }
                } else {
                    logger.warn("Empty response body when downloading file");
                    throw new ApiException("Empty response body");
                }
            }
        } catch (ApiException e) {
            // 重新抛出已有的ApiException
            logger.warn("API exception occurred during file download: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during file download: {}", e.getMessage(), e);
            throw new ApiException("File download failed: " + e.getMessage(), e);
        }
    }
}