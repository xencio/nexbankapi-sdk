package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankCrossPayRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCrossPayResponse;
import com.xencio.nextbankapi.sdk.v2.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 国际支付（境内外币支付、跨境支付）API使用示例
 * 对应接口：/api/v2/payment/crossPay
 */
public class NextBankCrossPayExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankCrossPayExample.class);

    public static void main(String[] args) {
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("https://qa.nexbankapi.com")
                .appId("0de973de75a1417899d9ee40dd98cd2a")
                .apiKey("lCAw8cdHxQ5zbpdbhSBhcG4bMaFoZQ0aE48MSKmmiCbs")
                .timeout(Duration.ofSeconds(30))
                .build();

        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            NextBankCrossPayRequest request = new NextBankCrossPayRequest();
            request.setBusinessTransNo("CROSSPAY20260520001");
            request.setPayAmount("100.00");
            request.setPayCurrency("CNY");
            request.setCrossBank("1");
            request.setScheduleDate("20260525");

            NextBankCrossPayRequest.FromAccountInfo fromAccount =
                    new NextBankCrossPayRequest.FromAccountInfo();
            fromAccount.setFromAccountNo("3310010010120101764531");
            fromAccount.setFromAccountName("银企直连验证通用勿动");
            fromAccount.setFromAccountCurrency("CNY");
            request.setFromAccountInfo(fromAccount);

            NextBankCrossPayRequest.FromBankInfo fromBank =
                    new NextBankCrossPayRequest.FromBankInfo();
            fromBank.setFromBankSwiftCode("ZJCBCN2N");
            fromBank.setFromBankName("浙商银行");
            fromBank.setFromBankCountry("CN");
            fromBank.setFromBankAddress("浙江省杭州市");
            request.setFromBankInfo(fromBank);

            NextBankCrossPayRequest.PayerInfo payer =
                    new NextBankCrossPayRequest.PayerInfo();
            payer.setFromCountry("CN");
            payer.setFromUnitCode("91330000MA1TEST01");
            request.setPayerInfo(payer);

            NextBankCrossPayRequest.ToAccountInfo toAccount =
                    new NextBankCrossPayRequest.ToAccountInfo();
            toAccount.setToAccountNo("3310010010120101764662");
            toAccount.setToAccountName("银企直连验证通用勿动");
            toAccount.setToAccountType("0");
            toAccount.setToAccountCurrency("CNY");
            request.setToAccountInfo(toAccount);

            NextBankCrossPayRequest.ToBankInfo toBank =
                    new NextBankCrossPayRequest.ToBankInfo();
            toBank.setToBankCountry("CN");
            request.setToBankInfo(toBank);

            NextBankCrossPayRequest.PayeeInfo payee =
                    new NextBankCrossPayRequest.PayeeInfo();
            payee.setToCountry("CN");
            payee.setToAddress("浙江省杭州市");
            request.setPayeeInfo(payee);

            NextBankCrossPayRequest.ApplicantInfo applicant =
                    new NextBankCrossPayRequest.ApplicantInfo();
            applicant.setApplicantName("示例申请人");
            applicant.setApplicantTel("13800000000");
            request.setApplicantInfo(applicant);

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            NextBankCrossPayResponse response = apiClient.execute(request);

            if (response.isSuccessResponse()) {
                logger.info("请求成功: {}", GsonUtil.toJson(response));
                if (response.getData() != null) {
                    logger.info("外部流水号: {}, 内部流水号: {}",
                            response.getData().getBusinessTransNo(),
                            response.getData().getPaySerialNo());
                }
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
