package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NxbBenefitResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * @author sunjinhang
 * @since 2026-06-01 15:11
 */
public class NextBankCustomerCreateOrderResponse extends NextBankResponse {

    private NxbBenefitResult data;

    public NxbBenefitResult getBenefitResult() {
        return data;
    }
}
