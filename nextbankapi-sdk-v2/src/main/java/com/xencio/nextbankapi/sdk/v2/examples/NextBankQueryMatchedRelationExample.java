package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankQueryMatchedRelationRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankQueryMatchedRelationResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 账户余额查询API使用示例
 */
public class NextBankQueryMatchedRelationExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankQueryMatchedRelationExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("http://localhost:8080/c4c3")
                .appId("0de973de75a1417899d9ee40dd98cd2a")
                .apiKey("lCAw8cdHxQ5zbpdbhSBhcG4bMaFoZQ0aE48MSKmmiCbs")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            // 实例化具体API对应的request类
            NextBankQueryMatchedRelationRequest request = new NextBankQueryMatchedRelationRequest();
            // 设置业务参数
            request.setPageNow(1);
            request.setAccountNo("5602");
            request.setAccountingDateId("20251224");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST744CBEAB906C3011");
            request.setHeader(header);

            // 执行请求
            NextBankQueryMatchedRelationResponse response = apiClient.execute(request);

            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response));
            }

        } catch (ApiException e) {
            logger.error("=== API调用出现异常 ===");
            logger.error("错误码: {}", e.getCode());
            logger.error("错误消息: {}", e.getMessage());
            logger.error("请求URL: {}", e.getRequestUrl());
            logger.error("请求体: {}", e.getRequestBody());
            logger.error("响应状态码: {}", e.getResponseStatusCode());
            logger.error("响应数据: {}", e.getData(), e);
        }
    }
}