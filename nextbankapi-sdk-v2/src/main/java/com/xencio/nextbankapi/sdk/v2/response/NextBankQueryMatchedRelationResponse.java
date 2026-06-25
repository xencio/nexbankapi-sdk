package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankBalanceResult;
import com.xencio.nextbankapi.sdk.v2.model.NextBankQueryMatchedRelation;
import com.xencio.nextbankapi.sdk.v2.model.NextBankQueryMatchedRelationResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 账户余额查询响应类
 * 对应接口：/api/v2/balance/history
 */
public class NextBankQueryMatchedRelationResponse extends NextBankResponse {
    private NextBankQueryMatchedRelationResult data;

    public NextBankQueryMatchedRelationResult getQueryMatchedRelationResult() {
        return data;
    }
}