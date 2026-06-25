package com.xencio.nextbankapi.sdk.v1.response;

import com.xencio.nextbankapi.sdk.v1.response.base.NextBankResponse;
import com.xencio.nextbankapi.sdk.v1.model.NextBankSignLinkResult;

/**
 * 获取直连签约链接响应类
 * 对应接口：/api/v1/sign/generateLink
 */
public class NextBankDirectSignLinkResponse extends NextBankResponse {

    private NextBankSignLinkResult data;

    public NextBankSignLinkResult getData() {
        return data;
    }
}