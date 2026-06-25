package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankTransferStatusResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 转账状态查询响应类
 * 对应接口：/api/v2/payment/transferStatus
 */
public class NextBankTransferStatusResponse extends NextBankResponse {
    private NextBankTransferStatusResult data;

    public NextBankTransferStatusResult getTransferStatusResult() {
        return data;
    }

    
}