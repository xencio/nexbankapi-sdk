package com.xencio.nextbankapi.sdk.internal.examples;

import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalTransferRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalTransferResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 转账示例
 * 演示如何使用NextBankInternalTransferRequest发送请求并处理响应
 */
public class NextBankInternalTransferExample {
    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalTransferExample.class);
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
            // 创建转账请求对象
            NextBankInternalTransferRequest request = new NextBankInternalTransferRequest();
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

            // 使用execute方法发送请求，返回转账响应
            NextBankInternalTransferResponse response = client.execute(request);

            // 调用成功，则处理业务逻辑
            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
            } else {
                logger.error("请求失败: {}", GsonUtil.toJson(response));
            }

        } catch (Exception e) {
            System.err.println("Transfer request failed: " + e.getMessage());
            logger.error("Transfer request failed", e);
        }
    }
}