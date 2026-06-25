package com.xencio.nextbankapi.sdk.v1.examples;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v1.exception.ApiException;
import com.xencio.nextbankapi.sdk.v1.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v1.request.NextBankAccountSignStatusRequest;
import com.xencio.nextbankapi.sdk.v1.request.NextBankDirectSignLinkRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankAccountSignStatusResponse;
import com.xencio.nextbankapi.sdk.v1.response.NextBankDirectSignLinkResponse;
import com.xencio.nextbankapi.sdk.v1.util.GsonUtil;

import java.time.Duration;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 云签约管理API使用示例
 */
public class NextBankCloudSignManagementExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankCloudSignManagementExample.class);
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
            NextBankDirectSignLinkRequest request = new NextBankDirectSignLinkRequest();
            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("groupName", "test");

            List<String> enterpriseNames = new ArrayList<>();
            enterpriseNames.add("CUSTD84C49A129E52968");
            enterpriseNames.add("CUSTD84C49A129E52969");

            requestBody.add("enterpriseNames", GsonUtil.toJsonTree(enterpriseNames));

            request.setRequestBody(GsonUtil.toJson(requestBody));

            // 执行请求
            NextBankDirectSignLinkResponse response = apiClient.execute(request);

            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
                logger.info("获取到的签约链接: {}",GsonUtil.toJson(response.getData()));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response));
            }


            /*
             * 获取账户签约状态
             */
            NextBankAccountSignStatusRequest request2 = new NextBankAccountSignStatusRequest();
            request2.setAccountNo("3310010010120101764531");
            request2.setBank("316331000106");
            request2.setPageNow(1);
            request2.setPageSize(10);

            // 执行请求
            NextBankAccountSignStatusResponse response2 = apiClient.execute(request2);

            // 调用成功，则处理业务逻辑
            if (response2.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response2));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response2));
            }

        } catch (ApiException e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        }
    }
}