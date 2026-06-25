package com.xencio.nextbankapi.sdk.v2.examples;

import com.xencio.nextbankapi.sdk.v2.NextBankApiClient;
import com.xencio.nextbankapi.sdk.v2.config.NextBankApiConfig;
import com.xencio.nextbankapi.sdk.v2.exception.ApiException;
import com.xencio.nextbankapi.sdk.v2.request.NextBankReceiptDownloadNewRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankReceiptDownloadNewResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * 银行回单下载API使用示例
 */
public class NextBankReceiptDownloadNewExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankReceiptDownloadNewExample.class);

    public static void main(String[] args) {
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
            NextBankReceiptDownloadNewRequest request = new NextBankReceiptDownloadNewRequest();
            // 设置业务参数（至少设置一个参数）
            request.setAccountNo("5602");
            request.setAccountingDateId("20251224");


            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUST744CBEAB906C3011");
            request.setHeader(header);

            // 下载文件
            String filePath = "D:/temp/bank_receipt.zip";

//            apiClient.downloadFile(request, filePath);
//            logger.info("文件下载成功，保存路径：{}", filePath);

            NextBankReceiptDownloadNewResponse response =  apiClient.downloadFile(request);
            byte[] fileBytes = response.getFileBytes();
            try(FileOutputStream fos = new FileOutputStream(filePath)){
                fos.write(fileBytes);
                logger.info("文件下载成功，保存路径：{}", filePath);
            } catch (IOException e) {
                e.printStackTrace();
            }


//            if (dataResult == null) {
//                logger.error("文件下载失败：{}", response.getMessage());
//            } else {
//                try {
//                    base64ToFile(dataResult.getFileBase64(), new File(filePath));
//                    logger.info("文件下载成功，保存路径：{}", filePath);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    logger.error("文件保存失败: {}", e.getMessage(), e);
//                }
//            }
        } catch (ApiException e) {
            logger.error("API调用失败: {}", e.getMessage(), e);
        } catch (Exception e) {
            logger.error("文件保存失败: {}", e.getMessage(), e);
        }
    }

}