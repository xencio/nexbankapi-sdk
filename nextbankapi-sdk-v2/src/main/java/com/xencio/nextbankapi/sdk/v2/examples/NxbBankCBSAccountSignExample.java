package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.model.NxbBankCBSAccount;
import com.xencio.nextbankapi.sdk.v2.request.NxbBankCBSAccountSignRequest;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 账户余额查询API使用示例
 */
public class NxbBankCBSAccountSignExample {

    private static final Logger logger = LoggerFactory.getLogger(NxbBankCBSAccountSignExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("http://localhost:8000/c4c3")
                .appId("308ad10e6c344988ab8a3e564daa4d12")
                .apiKey("VuVWYBHyC88q5qqFb53fl8wLFgLFic2izwExt9iO6tum")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            // 实例化具体API对应的request类
            NxbBankCBSAccountSignRequest request = new NxbBankCBSAccountSignRequest();
            request.setConfigCode("bca06fcdb8904d4d926a04d9d3cbe241");
            NxbBankCBSAccount account = new NxbBankCBSAccount();
            List<NxbBankCBSAccount> list = new ArrayList<>();
                account.setAccountCode("382841102087001");
            account.setAccountName("长虹（香港）贸易有限公司");
            account.setBank("BCM");
            account.setViewDetailsTransactions(1);
            list.add(account);
            request.setDirectAccounts(list);


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST11485186FD455059");
            request.setHeader(header);

            // 执行请求
            NextBankResponse response = apiClient.execute(request);

            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                System.out.println(GsonUtil.toJson(response));
                logger.info("请求成功: {}", GsonUtil.toJson(response));
            } else {
                System.out.println(GsonUtil.toJson(response));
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