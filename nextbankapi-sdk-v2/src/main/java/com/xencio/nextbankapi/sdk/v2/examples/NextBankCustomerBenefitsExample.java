package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankCustomerBenefitsRequest;
import com.xencio.nextbankapi.sdk.v2.request.NextBankCustomerCreateOrderRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCustomerBenefitsResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCustomerCreateOrderResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * @author sunjinhang
 * @since 2026-06-01 15:22
 */
public class NextBankCustomerBenefitsExample {
    private static final Logger logger = LoggerFactory.getLogger(NextBankCustomerBenefitsExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("http://localhost:8000/c4c3")
                .appId("ccad298dac4b4aa59ec52ddd544d012e")
                .apiKey("RgpykYflqqcx7hi06hbp0tlIr8NaTJqlApgfZnX81oTP")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {

            NextBankCustomerBenefitsRequest request = new NextBankCustomerBenefitsRequest();


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST1C4CF592B4F07857");
            request.setHeader(header);

            // 执行请求
            NextBankCustomerBenefitsResponse response = apiClient.execute(request);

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
