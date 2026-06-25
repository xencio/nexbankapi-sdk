package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankBranchResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 创建客户响应类
 * 对应接口：/api/v2/customer/create
 */
public class NextBankBranchSearchResponse extends NextBankResponse {
    private NextBankBranchResult data;
    public NextBankBranchResult getBankBranchResult() {
        return data;
    }
}