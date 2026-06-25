package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankSalaryPayResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 代发接口
 * 对应接口：/api/v2/payment/salaryPay
 *
 * @author sunjinhang
 * @since 2026-06-03 10:52
 */
public class NextBankSalaryPayResponse extends NextBankResponse {

    private NextBankSalaryPayResult data;

    public NextBankSalaryPayResult getSalaryPayResult() {
        return data;
    }
}
