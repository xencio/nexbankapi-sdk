package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankAccountSignResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 获取账户签约状态响应类
 * 对应接口：/api/v2/sign/account/detail
 */
public class NextBankAccountSignStatusResponse extends NextBankResponse {
    private NextBankAccountSignResult data;

    public NextBankAccountSignResult getSignResult() {
        return data;
    }
}