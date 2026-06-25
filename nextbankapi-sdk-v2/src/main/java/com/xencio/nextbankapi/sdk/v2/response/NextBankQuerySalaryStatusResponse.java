package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankQuerySalaryStatusResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 代发状态查询接口
 * 对应接口：/api/v2/payment/querySalaryStatus
 *
 * @author sunjinhang
 * @since 2026-06-03 10:53
 */
public class NextBankQuerySalaryStatusResponse extends NextBankResponse {

    private NextBankQuerySalaryStatusResult data;

    public NextBankQuerySalaryStatusResult getQuerySalaryStatusResult() {
        return data;
    }
}
