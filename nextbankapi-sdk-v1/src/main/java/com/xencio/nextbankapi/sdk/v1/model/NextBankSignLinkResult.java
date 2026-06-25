package com.xencio.nextbankapi.sdk.v1.model;

/**
 * 签约链接数据模型
 * 包含签约链接信息
 */
public class NextBankSignLinkResult {
    
    private String signLink;

    public NextBankSignLinkResult() {
    }

    public String getSignLink() {
        return signLink;
    }

    public void setSignLink(String signLink) {
        this.signLink = signLink;
    }

    @Override
    public String toString() {
        return "SignLinkData{" +
                "signLink='" + signLink + '\'' +
                '}';
    }
}