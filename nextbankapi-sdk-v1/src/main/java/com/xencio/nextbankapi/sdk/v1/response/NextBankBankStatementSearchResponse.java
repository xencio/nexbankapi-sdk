package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.model.NextBankBankStatementSearchResult;
import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;

/**
 * 获取账户签约状态响应类
 * 对应接口：对应接口：/api/v1/bs/list
 */
public class NextBankBankStatementSearchResponse extends NextBankResponse {
    private NextBankBankStatementSearchResult data;
    public NextBankBankStatementSearchResult getData() {
        return data;
    }
}
