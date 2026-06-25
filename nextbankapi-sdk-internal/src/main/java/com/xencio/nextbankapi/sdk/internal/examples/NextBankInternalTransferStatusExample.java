package com.xencio.nextbankapi.sdk.internal.examples;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalTransferStatusRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalTransferStatusResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 转账状态查询示例
 * 演示如何使用NextBankInternalTransferStatusRequest发送请求并处理响应
 */
public class NextBankInternalTransferStatusExample {
    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalTransferStatusExample.class);

    public static void main(String[] args) {
        // 使用构建器模式创建配置对象
        NextBankInternalApiConfig config = new NextBankInternalApiConfig.Builder()
                .baseUrl("http://localhost:8000/c4c3")
                .appId("ccad298dac4b4aa59ec52ddd544d012e")
                .apiKey("RgpykYflqqcx7hi06hbp0tlIr8NaTJqlApgfZnX81oTP")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 创建客户端实例
        NextBankInternalApiClient client = new NextBankInternalApiClient(config);

        try {
            // 创建转账状态请求对象
            NextBankInternalTransferStatusRequest request = new NextBankInternalTransferStatusRequest();

            request.setBusinessTransNo("TRANS2025102400013");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            // 使用execute方法发送请求，返回转账状态响应
            NextBankInternalTransferStatusResponse response = client.execute(request);

            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response));
            }

        } catch (Exception e) {
            System.err.println("Transfer status request failed: " + e.getMessage());
            logger.error("Transfer status request failed", e);
        }
    }
}