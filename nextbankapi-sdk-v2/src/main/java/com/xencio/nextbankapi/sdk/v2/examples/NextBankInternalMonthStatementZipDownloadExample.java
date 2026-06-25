package com.xencio.nextbankapi.sdk.v2.examples;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankMonthStatementZipDownloadRequest;
import com.xencio.nextbankapi.sdk.v2.request.NextBankReceiptDownloadNewRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankMonthStatementZipDownloadResponse;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadNewResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 月对账单下载示例
 * 演示如何使用NextBankInternalMonthStatementZipDownloadExample发送请求并处理响应
 */
public class NextBankInternalMonthStatementZipDownloadExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalMonthStatementZipDownloadExample.class);

    public static void main(String[] args) {
        // 使用构建器模式创建配置对象
        NextBankApiConfig config = new NextBankApiConfig.Builder()
                .baseUrl("https://qa.nexbankapi.com")
                .appId("0de973de75a1417899d9ee40dd98cd2a")
                .apiKey("lCAw8cdHxQ5zbpdbhSBhcG4bMaFoZQ0aE48MSKmmiCbs")
                .timeout(Duration.ofSeconds(30))
                .build();

        // 实例化客户端
        NextBankApiClient apiClient = new NextBankApiClient(config);

        try {
            // 实例化具体API对应的request类
            NextBankMonthStatementZipDownloadRequest request = new NextBankMonthStatementZipDownloadRequest();
            // 设置业务参数（至少设置一个参数）
            request.setAccountNo("5602");
            request.setTransactionEndMonthId(20251224);
            request.setTransactionStartMonthId(20251201);


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST744CBEAB906C3011");
            request.setHeader(header);

            // 下载文件
            String filePath = "D:/temp/bank_receipt.zip";

//            apiClient.downloadFile(request, filePath);
//            logger.info("文件下载成功，保存路径：{}", filePath);

            NextBankMonthStatementZipDownloadResponse response = apiClient.downloadFile(request);
            byte[] fileBytes = response.getFileBytes();
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(fileBytes);
                logger.info("文件下载成功，保存路径：{}", filePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (ApiException e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        } catch (Exception e) {
            logger.error("文件保存失败: {}", e.getMessage(), e);
        }
    }
}