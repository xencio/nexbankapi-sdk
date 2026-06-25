package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankAccount;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 签约账户更新响应类
 * 对应接口：/api/v2/sign/account/detail
 */
public class NextBankAccountUpdateResponse extends NextBankResponse {
    private NextBankAccount data;

    public NextBankAccount getAccountUpdateResult() {
        return data;
    }
}