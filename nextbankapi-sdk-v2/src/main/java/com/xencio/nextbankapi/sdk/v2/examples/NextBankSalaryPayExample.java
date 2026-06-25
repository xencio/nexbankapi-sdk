package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankSalaryPayRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankSalaryPayResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.*;

/**
 * 代发接口API使用示例
 */
public class NextBankSalaryPayExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankSalaryPayExample.class);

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
            NextBankSalaryPayRequest request = new NextBankSalaryPayRequest();
            // 设置业务参数
            request.setBusinessTransNo("TRANS202606030003");
            request.setFromAccountNo("********");
            request.setFromAccountName("*********");
            request.setPurpose("报销");
            request.setCrossBank("0");

            List<NextBankSalaryPayRequest.SalaryPayItem> list = new ArrayList<>();
            NextBankSalaryPayRequest.SalaryPayItem item = new NextBankSalaryPayRequest.SalaryPayItem();
            item.setItemTransNo("ITEM202606030003");
            item.setToAccountNo("*************");
            item.setToAccountName("****");
            item.setPayAmount("0.50");
            item.setToBankNo("310290000072");
            item.setToBankName("上海浦东发展银行长宁支行");
            item.setItemPostscript("报销");

            list.add(item);

            request.setList(Collections.singletonList(item));

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST164468A028264572");
            request.setHeader(header);

            logger.info("请求参数: {}", GsonUtil.toJson(request));

            // 执行请求
            NextBankSalaryPayResponse response = apiClient.execute(request);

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
