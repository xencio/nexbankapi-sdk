package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankCustomerResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 创建客户响应类
 * 对应接口：/api/v2/customer/create
 */
public class NextBankCreateCustomerResponse extends NextBankResponse {
    private NextBankCustomerResult data;
    public NextBankCustomerResult getCustomerResult() {
        return data;
    }
}