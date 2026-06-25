package com.xencio.nextbankapi.sdk.v1.examples;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v1.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v1.request.NextBankCommonPayEncryptRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCommonPayEncryptResponse;
import com.xencio.nextbankapi.sdk.v1.util.NextBankSmUtil;
import com.xencio.nextbankapi.sdk.v1.util.GsonUtil;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 通用支付API使用示例(国密加密)
 */
public class NextBankCommonPayEncryptExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankCommonPayEncryptExample.class);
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
            NextBankCommonPayEncryptRequest request = new NextBankCommonPayEncryptRequest();
            // 设置业务参数
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("businessTransNo", "TRANS2025102400013");
            jsonObject.addProperty("payAmount", "1");
            jsonObject.addProperty("crossBank", "0");
            jsonObject.addProperty("fromAccountCode", "3310010010120101764531");
            jsonObject.addProperty("fromAccountName", "银企直连验证通用勿动");
            jsonObject.addProperty("toAccountCode", "3310010010120101764662");
            jsonObject.addProperty("toAccountName", "银企直连验证通用勿动");
            jsonObject.addProperty("toAccountType", "0");
            jsonObject.addProperty("toBankName", "浙商银行股份有限公司杭州分行营业部");
            jsonObject.addProperty("toBankNo", "316331000106");
            jsonObject.addProperty("purpose", "贷款");
            jsonObject.addProperty("postscript", "贷款");
            jsonObject.addProperty("summary", "贷款");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");

            Map<String, String> result = NextBankSmUtil.prepareEncryptedRequestParams("MFkwEwYHKoZIzj0CAQYIKoEcz1UBgi0DQgAEe2ajb2csAHgzafpVOcXtnXkTkS7EpvCsYxXJJ+BFPhYL+7ah034eiRWCEjwK7o+LqvVW1VLAOUkjbD/G9Gi1Og==","MIGTAgEAMBMGByqGSM49AgEGCCqBHM9VAYItBHkwdwIBAQQggspTd2NXCzdZdkfrBB7o0HzrKeoOA/h/9o0fD+pZ11egCgYIKoEcz1UBgi2hRANCAATH/qJT8rIhE07+iYB/Jn2tBBFEs0Gp+SsYXhj3uLES9D9FN0LcS6Rpz05DTDkgPnMYp4i9+f2jZKW7hWO2Q45w",jsonObject.toString());

            header.put("xencio-key",result.get("xencio-key"));
            request.setHeader(header);
            request.setSign(result.get("sign"));
            request.setReqData(result.get("reqData"));

            // 执行请求
            NextBankCommonPayEncryptResponse response = apiClient.execute(request);
            logger.info("返回数据: {}", GsonUtil.toJson(response));
            Map<String, String> headers = response.getHeaders();
            if(headers != null){
                String encrptySm4Key = headers.get("xencio-key");
                String responseSign = response.getResponseBody().getSign();
                String responseData = response.getResponseBody().getRespData();
               JsonObject decryptResponse = NextBankSmUtil.decryptAndVerifyResponse("MFkwEwYHKoZIzj0CAQYIKoEcz1UBgi0DQgAEe2ajb2csAHgzafpVOcXtnXkTkS7EpvCsYxXJJ+BFPhYL+7ah034eiRWCEjwK7o+LqvVW1VLAOUkjbD/G9Gi1Og==","MIGTAgEAMBMGByqGSM49AgEGCCqBHM9VAYItBHkwdwIBAQQggspTd2NXCzdZdkfrBB7o0HzrKeoOA/h/9o0fD+pZ11egCgYIKoEcz1UBgi2hRANCAATH/qJT8rIhE07+iYB/Jn2tBBFEs0Gp+SsYXhj3uLES9D9FN0LcS6Rpz05DTDkgPnMYp4i9+f2jZKW7hWO2Q45w",encrptySm4Key,responseSign,responseData);
                logger.info("解密后的数据: {}", GsonUtil.toJson(decryptResponse));
            }
        } catch (Exception e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        }
    }
}