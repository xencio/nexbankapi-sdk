package com.xencio.nextbankapi.sdk.v1.examples;

import com.xencio.nextbankapi.sdk.v1.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v1.exception.ApiException;
import com.xencio.nextbankapi.sdk.v1.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v1.request.NextBankCreateCustomerRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCreateCustomerResponse;
import com.xencio.nextbankapi.sdk.v1.util.GsonUtil;

import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 客户管理API使用示例
 */
public class NextBankCustomerManagementExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankCustomerManagementExample.class);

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
            NextBankCreateCustomerRequest request = new NextBankCreateCustomerRequest();
            request.setCustomerName("张三");
            // 执行请求
            NextBankCreateCustomerResponse response = apiClient.execute(request);
            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response));
            }

        } catch (ApiException e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        }
    }
}