package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankReceiptDownloadRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * 银行回单下载API使用示例
 */
public class NextBankReceiptDownloadExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankReceiptDownloadExample.class);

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
            NextBankReceiptDownloadRequest request = new NextBankReceiptDownloadRequest();
            // 设置业务参数（至少设置一个参数）
            request.setUniqueNumber("FK13234123412341");
            // request.setTrxNum("13134243213231");
            // request.setInstructionId("FK13234123412341");
            // request.setBankTrxNumber("dbd80e64ae56e78cd5803680c1d940ed");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);

            // 下载文件
            String filePath = "/temp/";
            String downloadFileNme = apiClient.downloadFile(request, filePath);
            // d066930cd61b35c681f682756b0ce7e8_BCM-8257-8376-431203888015003224145-20260305-EER0004QS0170018 1.pdf
            logger.info("文件下载成功，保存路径：{}", filePath + downloadFileNme);

        } catch (ApiException e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        } catch (Exception e) {
            logger.error("文件保存失败: {}", e.getMessage(), e);
        }
    }
}