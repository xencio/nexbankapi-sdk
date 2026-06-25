package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankBranchSearchRequest;
import com.xencio.nextbankapi.sdk.v2.request.NextBankCreateCustomerRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankBranchSearchResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCreateCustomerResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 支行信息查询API使用示例
 */
public class NextBankBranchSearchExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankBranchSearchExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("https://sandbox-qa.nexbankapi.com")
                .appId("8db521d575ea4e27bee5d3174a9ca064")
                .apiKey("xvSaffDxeitQpNo35gJNcKhB5Bb3XnB5sf4uyVyWqVrH")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            NextBankBranchSearchRequest request = new NextBankBranchSearchRequest();
            request.setQueryType("full");
            request.setCode("001100011002");


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST3440E7B3E2DA3351");
            request.setHeader(header);

            // 执行请求
            NextBankBranchSearchResponse response = apiClient.execute(request);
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