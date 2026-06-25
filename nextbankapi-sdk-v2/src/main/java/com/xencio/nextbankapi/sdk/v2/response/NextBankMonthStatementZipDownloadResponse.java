package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 月账单下载响应类
 * 对应接口：/api/v2/bs/monthstatement/download
 */
public class NextBankMonthStatementZipDownloadResponse extends NextBankResponse {
    private byte[] fileBytes;

    public void setFileBytes(byte[] fileBytes) {
        this.fileBytes = fileBytes;
    }

    public byte[] getFileBytes() {
        return fileBytes;
    }

}