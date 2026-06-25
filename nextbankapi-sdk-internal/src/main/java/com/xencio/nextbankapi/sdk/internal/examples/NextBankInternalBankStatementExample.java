package com.xencio.nextbankapi.sdk.internal.examples;

import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalBankStatementRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalBankStatementResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 银行流水查询示例
 * 演示如何使用NextBankInternalBankStatementRequest发送请求并处理响应
 */
public class NextBankInternalBankStatementExample {
    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalBankStatementExample.class);
    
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
            // 创建银行流水请求对象
            NextBankInternalBankStatementRequest request = new NextBankInternalBankStatementRequest();

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            // 添加查询参数
            request.addQueryParam("accountCode", "3310010010120101764531");
            request.addQueryParam("beginDate", "20251126");
            request.addQueryParam("endDate", "20251126");
            request.addQueryParam("dataFormat", "xencio");


            // 使用execute方法发送请求，返回银行流水响应
            NextBankInternalBankStatementResponse response = client.execute(request);
            System.out.println("Status Code: " + response.getData());


        } catch (Exception e) {
            System.err.println("Bank statement request failed: " + e.getMessage());
            logger.error("Bank statement request failed", e);
        }
    }
}