package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.model.NextBankBalanceResult;
import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;

/**
 * 账户余额查询响应类
 * 对应接口：/api/v1/bs/dailyBalance
 */
public class NextBankAccountBalanceSearchResponse extends NextBankResponse {
    private NextBankBalanceResult data;

    public NextBankBalanceResult getData() {
        return data;
    }
}