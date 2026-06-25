package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankAccountUpdateRequest;
import com.xencio.nextbankapi.sdk.v2.request.NextBankCommonPayRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankAccountUpdateResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCommonPayResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 账号更新示例
 */
public class NextBankAccountUpdateExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankAccountUpdateExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("http://localhost:8080/c4c3")
                .appId("8db521d575ea4e27bee5d3174a9ca064")
                .apiKey("xvSaffDxeitQpNo35gJNcKhB5Bb3XnB5sf4uyVyWqVrH")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            // 实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：common.pay
            NextBankAccountUpdateRequest request = new NextBankAccountUpdateRequest();
            request.setAccountNo("20260401001");
            request.setAccountName("测试企业2");
            request.setUuid("24e87ed2ce344c0881088227350475d7");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST3440E7B3E2DA3351");
            request.setHeader(header);

            // 执行请求
            NextBankAccountUpdateResponse response = apiClient.execute(request);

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