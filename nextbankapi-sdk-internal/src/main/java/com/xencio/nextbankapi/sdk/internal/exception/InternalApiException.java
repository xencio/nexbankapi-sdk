package com.xencio.nextbankapi.sdk.internal.exception;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 内部API调用过程中的统一异常类
 */
public class InternalApiException extends IOException {
    private static final Logger logger = LoggerFactory.getLogger(InternalApiException.class);

    private String code = "500";
    private String message;
    private Object data;
    private String requestUrl;
    private String requestBody;
    private Integer responseStatusCode;
    
    public InternalApiException(String message) {
       this.message = message;
       logger.debug("Created InternalApiException with message: {}", message);
    }
    
    public InternalApiException(String message, Throwable cause) {
        super(message, cause);
        this.message = message;
        logger.debug("Created InternalApiException with message: {} and cause: {}", message, cause.getClass().getSimpleName());
    }
    
    public InternalApiException(String statusCode, String message) {
        this.code = statusCode;
        this.message = message;
        logger.debug("Created InternalApiException with status code: {} and message: {}", statusCode, message);
    }
    
    public InternalApiException(String statusCode, String message, String responseBody) {
        this.code = statusCode;
        this.message = message;
        this.data = responseBody;
        logger.debug("Created InternalApiException with status code: {}, message: {}, response body length: {}", statusCode, message, responseBody != null ? responseBody.length() : 0);
    }
    
    public InternalApiException(String message, String requestUrl, String requestBody, Integer responseStatusCode, String responseBody) {
        this.message = message;
        this.requestUrl = requestUrl;
        this.requestBody = requestBody;
        this.responseStatusCode = responseStatusCode;
        this.data = responseBody;
        
        // 根据响应状态码设置错误码
        if (responseStatusCode != null) {
            this.code = String.valueOf(responseStatusCode);
            if (responseStatusCode == 404) {
                this.message = "请求的API接口未找到 (404 Not Found): " + requestUrl;
            } else if (responseStatusCode >= 500) {
                this.message = "服务器内部错误 (" + responseStatusCode + "): " + message;
            } else if (responseStatusCode >= 400) {
                this.message = "客户端请求错误 (" + responseStatusCode + "): " + message;
            }
            logger.debug("Created InternalApiException with detailed info - status code: {}, message: {}, request URL: {}, request body length: {}, response body length: {}", 
                responseStatusCode, message, requestUrl, requestBody != null ? requestBody.length() : 0, responseBody != null ? responseBody.length() : 0);
        }
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getRequestUrl() {
        return requestUrl;
    }

    public void setRequestUrl(String requestUrl) {
        this.requestUrl = requestUrl;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public Integer getResponseStatusCode() {
        return responseStatusCode;
    }

    public void setResponseStatusCode(Integer responseStatusCode) {
        this.responseStatusCode = responseStatusCode;
    }
}