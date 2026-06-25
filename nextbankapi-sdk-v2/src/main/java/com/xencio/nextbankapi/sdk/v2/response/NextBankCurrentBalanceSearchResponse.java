package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankCurrentBalanceResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 账户实时余额查询响应类
 * 对应接口：/api/v2/bs/dailyBalance
 */
public class NextBankCurrentBalanceSearchResponse extends NextBankResponse {
    private NextBankCurrentBalanceResult data;

    public NextBankCurrentBalanceResult getCurrentAccountBalanceResult() {
        return data;
    }
}