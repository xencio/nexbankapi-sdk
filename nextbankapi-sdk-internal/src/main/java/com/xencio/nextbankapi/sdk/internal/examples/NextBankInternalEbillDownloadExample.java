package com.xencio.nextbankapi.sdk.internal.examples;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.internal.NextBankInternalApiClient;
import com.xencio.nextbankapi.sdk.internal.config.NextBankInternalApiConfig;
import com.xencio.nextbankapi.sdk.internal.model.NextBankInternalEbillDownloadResult;
import com.xencio.nextbankapi.sdk.internal.request.NextBankInternalEbillDownloadRequest;
import com.xencio.nextbankapi.sdk.internal.response.NextBankInternalEbillDownloadResponse;
import com.xencio.nextbankapi.sdk.internal.util.GsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * NextBank Internal API Client 电子账单下载示例
 * 演示如何使用NextBankInternalEbillDownloadRequest发送请求并处理响应
 */
public class NextBankInternalEbillDownloadExample {

    private static final Logger logger = LoggerFactory.getLogger(NextBankInternalEbillDownloadExample.class);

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
            // 创建电子账单下载请求对象
            NextBankInternalEbillDownloadRequest request = new NextBankInternalEbillDownloadRequest();

            request.addQueryParam("accountCode", "3310010010120101764531");
            request.addQueryParam("currency", "CNY");
            request.addQueryParam("trxDate","20251126");
            request.addQueryParam("trxNumber","23072689120251126");
            request.addQueryParam("filename","yqwfw/tmp/23072689120251126YQW12512010954490001.pdf");

            Map<String, String> header = new HashMap<>();
            header.put("x-customer-code", "CUSTD84C49A129E52968");
            request.setHeader(header);


            // 使用execute方法发送请求，返回电子账单下载响应
            NextBankInternalEbillDownloadResponse response = client.execute(request);

            NextBankInternalEbillDownloadResult data = response.getData();

            JsonObject responseBody = data.getResponseBody();
            // 从响应中获取Base64编码的数据并解码为字节数组
            String base64Data = responseBody.get("data").getAsString();
            byte[] fileData = Base64.getDecoder().decode(base64Data);
            
            String fileName = responseBody.has("filename") ? 
                responseBody.get("filename").getAsString() : "downloaded_file.pdf";
            
            String baseUrl = "/Users/sunjinhang/Downloads";
            
            String filePath = baseUrl + "/" + fileName;
            
            // 将数据写入文件
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(fileData);
                System.out.println("文件已成功保存到: " + filePath);
            } catch (IOException e) {
                System.err.println("保存文件时出错: " + e.getMessage());
                logger.error("保存文件时出错", e);
            }

            System.out.println("Response: " + GsonUtil.toJson(response));

        } catch (Exception e) {
            System.err.println("Ebill download request failed: " + e.getMessage());
            logger.error("Ebill download request failed", e);
        }
    }
}