package com.xencio.nextbankapi.sdk.v2.request;

import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCustomerBenefitsResponse;

/**
 * @author sunjinhang
 * @since 2026-06-01 15:16
 */
public class NextBankCustomerBenefitsRequest extends NextBankRequest<NextBankCustomerBenefitsResponse> {
    public NextBankCustomerBenefitsRequest() {
        setApiPath("/api/v2/customer/benefits");
        setHttpMethod("GET");
        setResponseClass(NextBankCustomerBenefitsResponse.class);
    }
}
