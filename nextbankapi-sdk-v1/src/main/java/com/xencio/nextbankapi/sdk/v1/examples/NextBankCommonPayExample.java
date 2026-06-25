package com.xencio.nextbankapi.sdk.v1.examples;

import com.xencio.nextbankapi.sdk.v1.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v1.exception.ApiException;
import com.xencio.nextbankapi.sdk.v1.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v1.request.NextBankCommonPayRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCommonPayResponse;
import com.xencio.nextbankapi.sdk.v1.util.GsonUtil;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 通用支付API使用示例
 */
public class NextBankCommonPayExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankCommonPayExample.class);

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
            // 实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：common.pay
            NextBankCommonPayRequest request = new NextBankCommonPayRequest();
            // 设置业务参数
            request.setBusinessTransNo("TRANS2025112400013");
            request.setPayAmount("1");
            request.setCrossBank("0");
            request.setFromAccountCode("3310010010120101764531");
            request.setFromAccountName("银企直连验证通用勿动");
            request.setToAccountCode("3310010010120101764662");
            request.setToAccountName("银企直连验证通用勿动");
            request.setToAccountType("0");
            request.setToBankName("浙商银行股份有限公司杭州分行营业部");
            request.setToBankNo("316331000106");
            request.setPurpose("贷款");
            request.setPostscript("贷款");
            request.setSummary("贷款");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            // 执行请求
            NextBankCommonPayResponse response = apiClient.execute(request);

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