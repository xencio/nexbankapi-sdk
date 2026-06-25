package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

import java.io.InputStream;

/**
 * 银行回单下载响应类
 * 对应接口：/api/v2/ebill/download
 */
public class NextBankReceiptDownloadNewResponse extends NextBankResponse {
    private byte[] fileBytes;

    public void setFileBytes(byte[] fileBytes) {
        this.fileBytes = fileBytes;
    }

    public byte[] getFileBytes() {
        return fileBytes;
    }

}