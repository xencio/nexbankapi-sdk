package com.xencio.nextbankapi.sdk.v1.request;

import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v1.response.NextBankReceiptDownloadResponse;

/**
 * 银行回单下载请求对象
 * 对应接口：/api/v1/ebill/download
 */
public class NextBankReceiptDownloadRequest extends NextBankRequest<NextBankReceiptDownloadResponse> {
    
    private String bankStatementId;
    private String trxNum;
    private String instructionId;
    private String bankTrxNumber;
    
    public NextBankReceiptDownloadRequest() {
        setApiPath("/api/v1/ebill/download");
        setHttpMethod("GET");
        setResponseClass(NextBankReceiptDownloadResponse.class);
    }
    
    public void setBankStatementId(String bankStatementId) {
        this.bankStatementId = bankStatementId;
    }
    
    public NextBankReceiptDownloadRequest setTrxNum(String trxNum) {
        this.trxNum = trxNum;
        return this;
    }
    
    public NextBankReceiptDownloadRequest setInstructionId(String instructionId) {
        this.instructionId = instructionId;
        return this;
    }
    
    public NextBankReceiptDownloadRequest setBankTrxNumber(String bankTrxNumber) {
        this.bankTrxNumber = bankTrxNumber;
        return this;
    }
    
    @Override
    public String getRequestBody() {
        return null; // GET请求没有请求体
    }
    
    @Override
    public NextBankRequest<NextBankReceiptDownloadResponse> addQueryParam(String key, String value) {
        return super.addQueryParam(key, value);
    }
    
    @Override
    public java.util.Map<String, String> getQueryParams() {
        java.util.Map<String, String> queryParams = super.getQueryParams();
        if (bankStatementId != null) {
            queryParams.put("bankStatementId", bankStatementId);
        }
        if (trxNum != null) {
            queryParams.put("trxNum", trxNum);
        }
        if (instructionId != null) {
            queryParams.put("instructionId", instructionId);
        }
        if (bankTrxNumber != null) {
            queryParams.put("bankTrxNumber", bankTrxNumber);
        }
        return queryParams;
    }
}