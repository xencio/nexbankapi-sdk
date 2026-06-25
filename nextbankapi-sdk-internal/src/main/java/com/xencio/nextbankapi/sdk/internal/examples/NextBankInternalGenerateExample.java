package com.xencio.nextbankapi.sdk.internal.examples;

import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalGenerateRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalGenerateResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 电子账单生成示例
 * 演示如何使用NextBankInternalGenerateRequest发送请求并处理响应
 */
public class NextBankInternalGenerateExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalGenerateExample.class);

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
            // 创建电子账单生成请求对象
            NextBankInternalGenerateRequest request = new NextBankInternalGenerateRequest();

            request.addQueryParam("accountCode", "3310010010120101764531");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            // 使用execute方法发送请求，返回电子账单生成响应
            NextBankInternalGenerateResponse response = client.execute(request);

            System.out.println("Response: " + GsonUtil.toJson(response));

        } catch (Exception e) {
            System.err.println("Ebill generate request failed: " + e.getMessage());
            logger.error("Ebill generate request failed", e);
        }
    }
}