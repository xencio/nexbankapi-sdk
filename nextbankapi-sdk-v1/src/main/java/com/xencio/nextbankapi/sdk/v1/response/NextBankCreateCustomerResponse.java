package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.model.NextBankCustomerResult;
import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;

/**
 * 创建客户响应类
 * 对应接口：/api/v1/customer/create
 */
public class NextBankCreateCustomerResponse extends NextBankResponse {
    private NextBankCustomerResult data;
    public NextBankCustomerResult getData() {
        return data;
    }
}