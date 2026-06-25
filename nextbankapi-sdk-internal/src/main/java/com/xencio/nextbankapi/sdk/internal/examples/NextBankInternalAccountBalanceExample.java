package com.xencio.nextbankapi.sdk.internal.examples;

import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalAccountBalanceRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalAccountBalanceResponse;
import com.xencio.nextbankapi.sdk.internal.response.base.NextBankInternalResponse;
import com.xencio.nextbankapi.sdk.internal.request.base.NextBankInternalRequest;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 使用示例
 * 演示GET和POST请求如何返回封装的HTTP响应
 */
public class NextBankInternalAccountBalanceExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalAccountBalanceExample.class);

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

            // 创建请求对象
            NextBankInternalAccountBalanceRequest request = new NextBankInternalAccountBalanceRequest();
            request.addQueryParam("accountCode", "3310010010120101764531");
            request.addQueryParam("currency", "CNY");


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            
            // 使用execute方法发送GET请求，返回封装的HTTP响应
            NextBankInternalAccountBalanceResponse response = client.execute(request);
            
            System.out.println("Status Code: " + GsonUtil.toJson(response.getData()));
            
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
            logger.error("Request failed", e);
        }
    }
}