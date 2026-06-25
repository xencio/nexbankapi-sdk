package com.xencio.nextbankapi.sdk.v1.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v1.response.NextBankCommonPayResponse;
import com.xencio.nextbankapi.sdk.v1.request.base.NextBankRequest;

/**
 * 通用支付API请求类
 * 对应接口：/api/v1/payment/commonPay
 */
public class NextBankCommonPayRequest extends NextBankRequest<NextBankCommonPayResponse> {
    
    private String businessTransNo;
    private String payAmount;
    private String crossBank;
    private String fromAccountCode;
    private String fromAccountName;
    private String toAccountCode;
    private String toAccountName;
    private String toAccountType;
    private String toBankName;
    private String toBankNo;
    private String purpose;
    private String postscript;
    private String summary;
    private String metaJson;

    private String scheduleDate;

    public NextBankCommonPayRequest() {
        setApiPath("/api/v1/payment/commonPay");
        setHttpMethod("POST");
        setResponseClass(NextBankCommonPayResponse.class);
    }

    public String getBusinessTransNo() {
        return businessTransNo;
    }

    public void setBusinessTransNo(String businessTransNo) {
        this.businessTransNo = businessTransNo;
    }

    public String getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(String payAmount) {
        this.payAmount = payAmount;
    }

    public String getCrossBank() {
        return crossBank;
    }

    public void setCrossBank(String crossBank) {
        this.crossBank = crossBank;
    }

    public String getFromAccountCode() {
        return fromAccountCode;
    }

    public void setFromAccountCode(String fromAccountCode) {
        this.fromAccountCode = fromAccountCode;
    }

    public String getFromAccountName() {
        return fromAccountName;
    }

    public void setFromAccountName(String fromAccountName) {
        this.fromAccountName = fromAccountName;
    }

    public String getToAccountCode() {
        return toAccountCode;
    }

    public void setToAccountCode(String toAccountCode) {
        this.toAccountCode = toAccountCode;
    }

    public String getToAccountName() {
        return toAccountName;
    }

    public void setToAccountName(String toAccountName) {
        this.toAccountName = toAccountName;
    }

    public String getToAccountType() {
        return toAccountType;
    }

    public void setToAccountType(String toAccountType) {
        this.toAccountType = toAccountType;
    }

    public String getToBankName() {
        return toBankName;
    }

    public void setToBankName(String toBankName) {
        this.toBankName = toBankName;
    }

    public String getToBankNo() {
        return toBankNo;
    }

    public void setToBankNo(String toBankNo) {
        this.toBankNo = toBankNo;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getPostscript() {
        return postscript;
    }

    public void setPostscript(String postscript) {
        this.postscript = postscript;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getMetaJson() {
        return metaJson;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }

    public String getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(String scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        params.addProperty("businessTransNo", businessTransNo);
        params.addProperty("payAmount", payAmount);
        params.addProperty("crossBank", crossBank);
        params.addProperty("fromAccountCode", fromAccountCode);
        params.addProperty("fromAccountName", fromAccountName);
        params.addProperty("toAccountCode", toAccountCode);
        params.addProperty("toAccountName", toAccountName);
        params.addProperty("toAccountType", toAccountType);
        params.addProperty("toBankName", toBankName);
        params.addProperty("toBankNo", toBankNo);
        params.addProperty("purpose", purpose);
        params.addProperty("postscript", postscript);
        params.addProperty("summary", summary);
        params.addProperty("metaJson", metaJson);
        params.addProperty("scheduleDate", scheduleDate);
        return params.toString();
    }
}