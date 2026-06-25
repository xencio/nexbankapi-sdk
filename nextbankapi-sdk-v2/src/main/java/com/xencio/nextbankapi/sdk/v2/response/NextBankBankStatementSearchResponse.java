package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankBankStatementSearchResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 获取账户签约状态响应类
 * 对应接口：对应接口：/api/v2/bs/list
 */
public class NextBankBankStatementSearchResponse extends NextBankResponse {
    private NextBankBankStatementSearchResult data;
    public NextBankBankStatementSearchResult getBankStatementResult() {
        return data;
    }
}
