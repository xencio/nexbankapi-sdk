package com.xencio.nextbankapi.sdk.v2.response;

import com.xencio.nextbankapi.sdk.v2.model.NextBankSignLinkResult;
import com.xencio.nextbankapi.sdk.v2.response.base.NextBankResponse;

/**
 * 获取直连签约链接响应类
 * 对应接口：/api/v2/sign/generateLink
 */
public class NextBankDirectSignLinkResponse extends NextBankResponse {

    private NextBankSignLinkResult data;

    public NextBankSignLinkResult getSignLinkResult() {
        return data;
    }
}