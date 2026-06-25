package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.model.NextBankTransferStatusResult;
import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;

/**
 * 转账状态查询响应类
 * 对应接口：/api/v1/payment/transferStatus
 */
public class NextBankTransferStatusResponse extends NextBankResponse {
    private NextBankTransferStatusResult data;

    public NextBankTransferStatusResult getData() {
        return data;
    }

    
}