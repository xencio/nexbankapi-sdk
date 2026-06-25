package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankQuerySalaryStatusRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankQuerySalaryStatusResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 代发状态查询接口API使用示例
 */
public class NextBankQuerySalaryStatusExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankQuerySalaryStatusExample.class);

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
            // 实例化具体API对应的request类
            NextBankQuerySalaryStatusRequest request = new NextBankQuerySalaryStatusRequest();
            // 设置业务参数
            request.setBusinessTransNo("TRANS202606030002");

            NextBankQuerySalaryStatusRequest.SalaryStatusItem item =
                    new NextBankQuerySalaryStatusRequest.SalaryStatusItem();
            item.setItemTransNo("ITEM202606030002");
            request.setList(Collections.singletonList(item));

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST164468A028264572");
            request.setHeader(header);

            logger.info("请求参数: {}", GsonUtil.toJson(request));

            // 执行请求
            NextBankQuerySalaryStatusResponse response = apiClient.execute(request);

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
