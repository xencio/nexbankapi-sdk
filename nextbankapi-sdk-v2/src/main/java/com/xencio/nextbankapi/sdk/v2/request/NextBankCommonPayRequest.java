package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCommonPayResponse;
import cn.hutool.core.util.StrUtil;
import java.io.Serializable;

/**
 * 通用支付API请求类
 * 对应接口：/api/v2/payment/commonPay
 */
public class NextBankCommonPayRequest extends NextBankRequest<NextBankCommonPayResponse> {
    
    private String businessTransNo;
    private String payAmount;
    private String crossBank;
    private String fromAccountNo;
    private String fromAccountName;
    private String toAccountNo;
    private String toAccountName;
    private String toAccountType;
    private String toBankName;
    private String toBankNo;
    private String purpose;
    private String postscript;
    private String summary;
    private String metaJson;
    private EBopInfo eBopInfo;

    private String scheduleDate;

    // ========== BOP 申报信息域 ==========

    public static class EBopInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        private String paymentType;
        private String unitCode;
        private String residentCountry;
        private String residentCountryName;
        private String paymentUnderBondedGoods;
        private String paymentTerm;
        private String paymentNature;
        private String transactionCode1;
        private String transactionRemark1;
        private String amount1;
        private String currency1;
        private String transactionCode2;
        private String transactionRemark2;
        private String amount2;
        private String currency2;
        private String contractNo;
        private String invoiceNo;
        private String safeApprovalNo;
        private String eBopRemark;


        public String getPaymentType() { return paymentType; }
        public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
        public String getUnitCode() { return unitCode; }
        public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
        public String getResidentCountry() { return residentCountry; }
        public void setResidentCountry(String residentCountry) { this.residentCountry = residentCountry; }
        public String getResidentCountryName() { return residentCountryName; }
        public void setResidentCountryName(String residentCountryName) { this.residentCountryName = residentCountryName; }
        public String getPaymentUnderBondedGoods() { return paymentUnderBondedGoods; }
        public void setPaymentUnderBondedGoods(String paymentUnderBondedGoods) { this.paymentUnderBondedGoods = paymentUnderBondedGoods; }
        public String getPaymentTerm() { return paymentTerm; }
        public void setPaymentTerm(String paymentTerm) { this.paymentTerm = paymentTerm; }
        public String getPaymentNature() { return paymentNature; }
        public void setPaymentNature(String paymentNature) { this.paymentNature = paymentNature; }
        public String getTransactionCode1() { return transactionCode1; }
        public void setTransactionCode1(String transactionCode1) { this.transactionCode1 = transactionCode1; }
        public String getTransactionRemark1() { return transactionRemark1; }
        public void setTransactionRemark1(String transactionRemark1) { this.transactionRemark1 = transactionRemark1; }
        public String getAmount1() { return amount1; }
        public void setAmount1(String amount1) { this.amount1 = amount1; }
        public String getCurrency1() { return currency1; }
        public void setCurrency1(String currency1) { this.currency1 = currency1; }
        public String getTransactionCode2() { return transactionCode2; }
        public void setTransactionCode2(String transactionCode2) { this.transactionCode2 = transactionCode2; }
        public String getTransactionRemark2() { return transactionRemark2; }
        public void setTransactionRemark2(String transactionRemark2) { this.transactionRemark2 = transactionRemark2; }
        public String getAmount2() { return amount2; }
        public void setAmount2(String amount2) { this.amount2 = amount2; }
        public String getCurrency2() { return currency2; }
        public void setCurrency2(String currency2) { this.currency2 = currency2; }
        public String getContractNo() { return contractNo; }
        public void setContractNo(String contractNo) { this.contractNo = contractNo; }
        public String getInvoiceNo() { return invoiceNo; }
        public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }
        public String getSafeApprovalNo() { return safeApprovalNo; }
        public void setSafeApprovalNo(String safeApprovalNo) { this.safeApprovalNo = safeApprovalNo; }

        public String geteBopRemark() {
            return eBopRemark;
        }

        public void seteBopRemark(String eBopRemark) {
            this.eBopRemark = eBopRemark;
        }
    }

    public NextBankCommonPayRequest() {
        setApiPath("/api/v2/payment/commonPay");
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

    public String getFromAccountNo() {
        return fromAccountNo;
    }

    public void setFromAccountNo(String fromAccountNo) {
        this.fromAccountNo = fromAccountNo;
    }

    public String getFromAccountName() {
        return fromAccountName;
    }

    public void setFromAccountName(String fromAccountName) {
        this.fromAccountName = fromAccountName;
    }

    public String getToAccountNo() {
        return toAccountNo;
    }

    public void setToAccountNo(String toAccountNo) {
        this.toAccountNo = toAccountNo;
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

    public EBopInfo geteBopInfo() {
        return eBopInfo;
    }

    public void seteBopInfo(EBopInfo eBopInfo) {
        this.eBopInfo = eBopInfo;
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
        addIfNotBlank(params, "businessTransNo", businessTransNo);
        addIfNotBlank(params, "payAmount", payAmount);
        addIfNotBlank(params, "crossBank", crossBank);
        addIfNotBlank(params, "fromAccountNo", fromAccountNo);
        addIfNotBlank(params, "fromAccountName", fromAccountName);
        addIfNotBlank(params, "toAccountNo", toAccountNo);
        addIfNotBlank(params, "toAccountName", toAccountName);
        addIfNotBlank(params, "toAccountType", toAccountType);
        addIfNotBlank(params, "toBankName", toBankName);
        addIfNotBlank(params, "toBankNo", toBankNo);
        addIfNotBlank(params, "purpose", purpose);
        addIfNotBlank(params, "postscript", postscript);
        addIfNotBlank(params, "summary", summary);
        addIfNotBlank(params, "metaJson", metaJson);
        addIfNotBlank(params, "scheduleDate", scheduleDate);
        if (eBopInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "paymentType", eBopInfo.getPaymentType());
            addIfNotBlank(o, "unitCode", eBopInfo.getUnitCode());
            addIfNotBlank(o, "residentCountry", eBopInfo.getResidentCountry());
            addIfNotBlank(o, "residentCountryName", eBopInfo.getResidentCountryName());
            addIfNotBlank(o, "paymentUnderBondedGoods", eBopInfo.getPaymentUnderBondedGoods());
            addIfNotBlank(o, "paymentTerm", eBopInfo.getPaymentTerm());
            addIfNotBlank(o, "paymentNature", eBopInfo.getPaymentNature());
            addIfNotBlank(o, "transactionCode1", eBopInfo.getTransactionCode1());
            addIfNotBlank(o, "transactionRemark1", eBopInfo.getTransactionRemark1());
            addIfNotBlank(o, "amount1", eBopInfo.getAmount1());
            addIfNotBlank(o, "currency1", eBopInfo.getCurrency1());
            addIfNotBlank(o, "transactionCode2", eBopInfo.getTransactionCode2());
            addIfNotBlank(o, "transactionRemark2", eBopInfo.getTransactionRemark2());
            addIfNotBlank(o, "amount2", eBopInfo.getAmount2());
            addIfNotBlank(o, "currency2", eBopInfo.getCurrency2());
            addIfNotBlank(o, "contractNo", eBopInfo.getContractNo());
            addIfNotBlank(o, "invoiceNo", eBopInfo.getInvoiceNo());
            addIfNotBlank(o, "safeApprovalNo", eBopInfo.getSafeApprovalNo());
            addIfNotBlank(o, "eBopRemark", eBopInfo.geteBopRemark());

            if (o.size() > 0) params.add("eBopInfo", o);
        }
        return params.toString();
    }

    private static void addIfNotBlank(JsonObject jo, String key, String value) {
        if (StrUtil.isNotBlank(value)) {
            jo.addProperty(key, value);
        }
    }
}