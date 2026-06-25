package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankGlobalTransferResponse;
import cn.hutool.core.util.StrUtil;

import java.io.Serializable;

/**
 * 全球支付API请求类
 * 对应接口：/api/v2/payment/globalTransfer
 */
public class NextBankGlobalTransferRequest extends NextBankRequest<NextBankGlobalTransferResponse> {

    private String businessTransNo;

    /** 付款金额（必填，最多两位小数） */
    private String payAmount;

    /** 付款币别（必填） */
    private String payCurrency;

    /** 付款方式，从付款规则查询接口获取 */
    private String payType;

    /**
     *支付方式
     * 0:现汇
     * 1:购汇
     * 2其他
     * 默认是0
     */
    private String remitType = "0";

    /**
     * 购汇金额
     *选择2购汇，购汇金额必填，购汇账户信同付款账户信息
     */
    private String purchaseAmount;

    /*
     *跨行标识
     * 0-本行 1-他行
     */
    private String crossBank;

    /** 计划付款日期（格式yyyyMMdd） */
    private String scheduleDate;

    /** 是否需复核后支付，对齐 CFA approvalRequired（如 CFA 境内外常用 0） */
    private String bankApprovalFlag;

    /** 付款用途 */
    private String purpose;

    /**
     *   附言
     */
    private String postscript;

    /**
     *   摘要
     */
    private String summary;


    private FromAccountInfo fromAccountInfo;

    private FromBankInfo fromBankInfo;

    private PayerInfo payerInfo;

    private ToAccountInfo toAccountInfo;

    private ToBankInfo toBankInfo;

    private PayeeInfo payeeInfo;

    private FeeInfo feeInfo;

    private ApplicantInfo applicantInfo;

    /**
     * 扩展字段，JSON字符串格式
     */
    private String metaJson;


    public static class FromAccountInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 付款账号（必填） */
        private String fromAccountNo;

        /** 付款账户名（必填） */
        private String fromAccountName;

        /**
         * 账户英文名称
         */
        private String fromAccountEnglishName;

        /** 付款账户币别（必填） */
        private String fromAccountCurrency;


        /**
         *      BUSINESS("00","对公"),
         *     PERSONAL("01","对私"),
         *     EMAIL("email","邮箱"),
         *     VENMO("venmo","Venmo账户")
         * 不传则默认 00。
         */
        private String fromAccountType = "00";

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

        public String getFromAccountEnglishName() {
            return fromAccountEnglishName;
        }

        public void setFromAccountEnglishName(String fromAccountEnglishName) {
            this.fromAccountEnglishName = fromAccountEnglishName;
        }

        public String getFromAccountCurrency() {
            return fromAccountCurrency;
        }

        public void setFromAccountCurrency(String fromAccountCurrency) {
            this.fromAccountCurrency = fromAccountCurrency;
        }

        public String getFromAccountType() {
            return fromAccountType;
        }

        public void setFromAccountType(String fromAccountType) {
            this.fromAccountType = fromAccountType;
        }
    }

    public static class FromBankInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 付款方SWIFT/BIC（必填） */
        private String fromBankSwiftCode;

        /**
         * 付款账号联行号（地方清算专用）
         */
        private String fromBankLocalCode;


        /** 付款方分行代码 */
        private String fromBankBranchCode;


        /** 付款账户银行（必填） */
        private String fromBankName;

        /** 付款账户银行分行名 */
        private String fromBankBranchName;

        /** 付款账户开户地（必填） */
        private String fromBankCountry;

        /**  付款账户开户行地址*/
        private String fromBankAddress;

        public String getFromBankSwiftCode() {
            return fromBankSwiftCode;
        }

        public void setFromBankSwiftCode(String fromBankSwiftCode) {
            this.fromBankSwiftCode = fromBankSwiftCode;
        }

        public String getFromBankLocalCode() {
            return fromBankLocalCode;
        }

        public void setFromBankLocalCode(String fromBankLocalCode) {
            this.fromBankLocalCode = fromBankLocalCode;
        }

        public String getFromBankBranchCode() {
            return fromBankBranchCode;
        }

        public void setFromBankBranchCode(String fromBankBranchCode) {
            this.fromBankBranchCode = fromBankBranchCode;
        }

        public String getFromBankName() {
            return fromBankName;
        }

        public void setFromBankName(String fromBankName) {
            this.fromBankName = fromBankName;
        }

        public String getFromBankBranchName() {
            return fromBankBranchName;
        }

        public void setFromBankBranchName(String fromBankBranchName) {
            this.fromBankBranchName = fromBankBranchName;
        }

        public String getFromBankCountry() {
            return fromBankCountry;
        }

        public void setFromBankCountry(String fromBankCountry) {
            this.fromBankCountry = fromBankCountry;
        }

        public String getFromBankAddress() {
            return fromBankAddress;
        }

        public void setFromBankAddress(String fromBankAddress) {
            this.fromBankAddress = fromBankAddress;
        }
    }
    public static class PayerInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /** 付款人所在国 */
        private String fromCountry;
        /**
         *
         */
        private String fromState;
        /**
         *
         */
        private String fromCity;
        /**
         *
         */
        private String fromAddress;


        /**
         * 组织机构代码类字段，不传则从企业档案 institutionCode，对齐 CFA fromUnitCode
         * */
        private String fromUnitCode;

        /** 对齐 CFA fromIndividualNo 付款人身份证号*/
        private String fromIndividualNo;

        /** 对齐 CFA individualType  付款人证件类型 */
        private String fromIndividualType;

        public String getFromCountry() {
            return fromCountry;
        }

        public void setFromCountry(String fromCountry) {
            this.fromCountry = fromCountry;
        }

        public String getFromState() {
            return fromState;
        }

        public void setFromState(String fromState) {
            this.fromState = fromState;
        }

        public String getFromCity() {
            return fromCity;
        }

        public void setFromCity(String fromCity) {
            this.fromCity = fromCity;
        }

        public String getFromAddress() {
            return fromAddress;
        }

        public void setFromAddress(String fromAddress) {
            this.fromAddress = fromAddress;
        }

        public String getFromUnitCode() {
            return fromUnitCode;
        }

        public void setFromUnitCode(String fromUnitCode) {
            this.fromUnitCode = fromUnitCode;
        }

        public String getFromIndividualNo() {
            return fromIndividualNo;
        }

        public void setFromIndividualNo(String fromIndividualNo) {
            this.fromIndividualNo = fromIndividualNo;
        }

        public String getFromIndividualType() {
            return fromIndividualType;
        }

        public void setFromIndividualType(String fromIndividualType) {
            this.fromIndividualType = fromIndividualType;
        }
    }

    public static class ToAccountInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 收款账号（必填） */
        private String toAccountNo;

        /** 收款账户名（必填） */
        private String toAccountName;

        /** 收款账户类型（必填，0-对公 1-对私） */
        private String toAccountType;

        /** 收款账户币别（必填） */
        private String toAccountCurrency;

        /** 收款账户别名 */
        private String toAccountAlias;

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

        public String getToAccountCurrency() {
            return toAccountCurrency;
        }

        public void setToAccountCurrency(String toAccountCurrency) {
            this.toAccountCurrency = toAccountCurrency;
        }

        public String getToAccountAlias() {
            return toAccountAlias;
        }

        public void setToAccountAlias(String toAccountAlias) {
            this.toAccountAlias = toAccountAlias;
        }
    }

    public static class ToBankInfo implements Serializable {
        private static final long serialVersionUID = 1L;



        /** 收款方SWIFT/BIC */
        private String toBankSwiftCode;

        /** 收款行号/联行号 */
        private String toBankLocalCode;

        /** 收款行分行代码 */
        private String toBankBranchCode;


        /** 收款行名称 */
        private String toBankName;

        /** 开户行英文名称 */
        private String toBankEnglishName;

        /** 收款账户所在国（必填） */
        private String toBankCountry;


        /** 收款行地址 */
        private String toBankAddress;

        public String getToBankSwiftCode() {
            return toBankSwiftCode;
        }

        public void setToBankSwiftCode(String toBankSwiftCode) {
            this.toBankSwiftCode = toBankSwiftCode;
        }

        public String getToBankLocalCode() {
            return toBankLocalCode;
        }

        public void setToBankLocalCode(String toBankLocalCode) {
            this.toBankLocalCode = toBankLocalCode;
        }

        public String getToBankBranchCode() {
            return toBankBranchCode;
        }

        public void setToBankBranchCode(String toBankBranchCode) {
            this.toBankBranchCode = toBankBranchCode;
        }

        public String getToBankName() {
            return toBankName;
        }

        public void setToBankName(String toBankName) {
            this.toBankName = toBankName;
        }

        public String getToBankEnglishName() {
            return toBankEnglishName;
        }

        public void setToBankEnglishName(String toBankEnglishName) {
            this.toBankEnglishName = toBankEnglishName;
        }

        public String getToBankCountry() {
            return toBankCountry;
        }

        public void setToBankCountry(String toBankCountry) {
            this.toBankCountry = toBankCountry;
        }

        public String getToBankAddress() {
            return toBankAddress;
        }

        public void setToBankAddress(String toBankAddress) {
            this.toBankAddress = toBankAddress;
        }
    }

    public static class PayeeInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 收款人所在国 */
        private String toCountry;

        /** 收款人所在州/省份 */
        private String toState;

        /** 收款人所在城市 */
        private String toCity;

        /** 收款人地址 */
        private String toAddress;


        /** 收款人邮箱 */
        private String toEmail;

        /** 收款人电话 */
        private String toPhone;

        public String getToCountry() {
            return toCountry;
        }

        public void setToCountry(String toCountry) {
            this.toCountry = toCountry;
        }

        public String getToState() {
            return toState;
        }

        public void setToState(String toState) {
            this.toState = toState;
        }

        public String getToCity() {
            return toCity;
        }

        public void setToCity(String toCity) {
            this.toCity = toCity;
        }

        public String getToAddress() {
            return toAddress;
        }

        public void setToAddress(String toAddress) {
            this.toAddress = toAddress;
        }

        public String getToEmail() {
            return toEmail;
        }

        public void setToEmail(String toEmail) {
            this.toEmail = toEmail;
        }

        public String getToPhone() {
            return toPhone;
        }

        public void setToPhone(String toPhone) {
            this.toPhone = toPhone;
        }
    }

    public static class FeeInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 费用承担方（1-付款方 2-收款方） */
        private String feePayer;


        /**
         *费用交付方式
         * 默认3账户
         * 1：现金
         * 2：支票
         * 3：账户
         */
        private String feePayType = "3";

        public String getFeePayer() {
            return feePayer;
        }

        public void setFeePayer(String feePayer) {
            this.feePayer = feePayer;
        }

        public String getFeePayType() {
            return feePayType;
        }

        public void setFeePayType(String feePayType) {
            this.feePayType = feePayType;
        }
    }

    public static class ApplicantInfo implements Serializable {
        private static final long serialVersionUID = 1L;


        /**
         *申请人姓名
         * 当payWay=SWIFT或者’CBP’
         * 必填
         */
        private String applicantName;
        /**
         *申请人电话
         * 当payWay=SWIFT或者’CBP’
         * 必填
         */
        private String applicantTel;

        public String getApplicantName() {
            return applicantName;
        }

        public void setApplicantName(String applicantName) {
            this.applicantName = applicantName;
        }

        public String getApplicantTel() {
            return applicantTel;
        }

        public void setApplicantTel(String applicantTel) {
            this.applicantTel = applicantTel;
        }
    }

    public NextBankGlobalTransferRequest() {
        setApiPath("/api/v2/payment/globalPay");
        setHttpMethod("POST");
        setResponseClass(NextBankGlobalTransferResponse.class);
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        addIfNotBlank(params, "businessTransNo", businessTransNo);
        addIfNotBlank(params, "payAmount", payAmount);
        addIfNotBlank(params, "payCurrency", payCurrency);
        addIfNotBlank(params, "payType", payType);
        addIfNotBlank(params, "remitType", remitType);
        addIfNotBlank(params, "purchaseAmount", purchaseAmount);
        addIfNotBlank(params, "crossBank", crossBank);
        addIfNotBlank(params, "scheduleDate", scheduleDate);
        addIfNotBlank(params, "bankApprovalFlag", bankApprovalFlag);
        addIfNotBlank(params, "purpose", purpose);
        addIfNotBlank(params, "postscript", postscript);
        addIfNotBlank(params, "summary", summary);
        addIfNotBlank(params, "metaJson", metaJson);

        if (fromAccountInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "fromAccountNo", fromAccountInfo.getFromAccountNo());
            addIfNotBlank(o, "fromAccountName", fromAccountInfo.getFromAccountName());
            addIfNotBlank(o, "fromAccountEnglishName", fromAccountInfo.getFromAccountEnglishName());
            addIfNotBlank(o, "fromAccountCurrency", fromAccountInfo.getFromAccountCurrency());
            addIfNotBlank(o, "fromAccountType", fromAccountInfo.getFromAccountType());
            if (o.size() > 0) {
                params.add("fromAccountInfo", o);
            }
        }
        if (fromBankInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "fromBankSwiftCode", fromBankInfo.getFromBankSwiftCode());
            addIfNotBlank(o, "fromBankLocalCode", fromBankInfo.getFromBankLocalCode());
            addIfNotBlank(o, "fromBankBranchCode", fromBankInfo.getFromBankBranchCode());
            addIfNotBlank(o, "fromBankName", fromBankInfo.getFromBankName());
            addIfNotBlank(o, "fromBankBranchName", fromBankInfo.getFromBankBranchName());
            addIfNotBlank(o, "fromBankCountry", fromBankInfo.getFromBankCountry());
            addIfNotBlank(o, "fromBankAddress", fromBankInfo.getFromBankAddress());
            if (o.size() > 0) {
                params.add("fromBankInfo", o);
            }
        }
        if (payerInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "fromCountry", payerInfo.getFromCountry());
            addIfNotBlank(o, "fromState", payerInfo.getFromState());
            addIfNotBlank(o, "fromCity", payerInfo.getFromCity());
            addIfNotBlank(o, "fromAddress", payerInfo.getFromAddress());
            addIfNotBlank(o, "fromUnitCode", payerInfo.getFromUnitCode());
            addIfNotBlank(o, "fromIndividualNo", payerInfo.getFromIndividualNo());
            addIfNotBlank(o, "fromIndividualType", payerInfo.getFromIndividualType());
            if (o.size() > 0) {
                params.add("payerInfo", o);
            }
        }
        if (toAccountInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toAccountNo", toAccountInfo.getToAccountNo());
            addIfNotBlank(o, "toAccountName", toAccountInfo.getToAccountName());
            addIfNotBlank(o, "toAccountType", toAccountInfo.getToAccountType());
            addIfNotBlank(o, "toAccountCurrency", toAccountInfo.getToAccountCurrency());
            addIfNotBlank(o, "toAccountAlias", toAccountInfo.getToAccountAlias());
            if (o.size() > 0) {
                params.add("toAccountInfo", o);
            }
        }
        if (toBankInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toBankSwiftCode", toBankInfo.getToBankSwiftCode());
            addIfNotBlank(o, "toBankLocalCode", toBankInfo.getToBankLocalCode());
            addIfNotBlank(o, "toBankBranchCode", toBankInfo.getToBankBranchCode());
            addIfNotBlank(o, "toBankName", toBankInfo.getToBankName());
            addIfNotBlank(o, "toBankEnglishName", toBankInfo.getToBankEnglishName());
            addIfNotBlank(o, "toBankCountry", toBankInfo.getToBankCountry());
            addIfNotBlank(o, "toBankAddress", toBankInfo.getToBankAddress());
            if (o.size() > 0) {
                params.add("toBankInfo", o);
            }
        }
        if (payeeInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toCountry", payeeInfo.getToCountry());
            addIfNotBlank(o, "toState", payeeInfo.getToState());
            addIfNotBlank(o, "toCity", payeeInfo.getToCity());
            addIfNotBlank(o, "toAddress", payeeInfo.getToAddress());
            addIfNotBlank(o, "toEmail", payeeInfo.getToEmail());
            addIfNotBlank(o, "toPhone", payeeInfo.getToPhone());
            if (o.size() > 0) {
                params.add("payeeInfo", o);
            }
        }
        if (feeInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "feePayer", feeInfo.getFeePayer());
            addIfNotBlank(o, "feePayType", feeInfo.getFeePayType());
            if (o.size() > 0) {
                params.add("feeInfo", o);
            }
        }
        if (applicantInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "applicantName", applicantInfo.getApplicantName());
            addIfNotBlank(o, "applicantTel", applicantInfo.getApplicantTel());
            if (o.size() > 0) {
                params.add("applicantInfo", o);
            }
        }
        return params.toString();
    }

    private static void addIfNotBlank(JsonObject jo, String key, String value) {
        if (StrUtil.isNotBlank(value)) {
            jo.addProperty(key, value);
        }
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

    public String getPayCurrency() {
        return payCurrency;
    }

    public void setPayCurrency(String payCurrency) {
        this.payCurrency = payCurrency;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getRemitType() {
        return remitType;
    }

    public void setRemitType(String remitType) {
        this.remitType = remitType;
    }

    public String getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(String purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public String getCrossBank() {
        return crossBank;
    }

    public void setCrossBank(String crossBank) {
        this.crossBank = crossBank;
    }

    public String getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(String scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    public String getBankApprovalFlag() {
        return bankApprovalFlag;
    }

    public void setBankApprovalFlag(String bankApprovalFlag) {
        this.bankApprovalFlag = bankApprovalFlag;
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

    public FromAccountInfo getFromAccountInfo() {
        return fromAccountInfo;
    }

    public void setFromAccountInfo(FromAccountInfo fromAccountInfo) {
        this.fromAccountInfo = fromAccountInfo;
    }

    public FromBankInfo getFromBankInfo() {
        return fromBankInfo;
    }

    public void setFromBankInfo(FromBankInfo fromBankInfo) {
        this.fromBankInfo = fromBankInfo;
    }

    public PayerInfo getPayerInfo() {
        return payerInfo;
    }

    public void setPayerInfo(PayerInfo payerInfo) {
        this.payerInfo = payerInfo;
    }

    public ToAccountInfo getToAccountInfo() {
        return toAccountInfo;
    }

    public void setToAccountInfo(ToAccountInfo toAccountInfo) {
        this.toAccountInfo = toAccountInfo;
    }

    public ToBankInfo getToBankInfo() {
        return toBankInfo;
    }

    public void setToBankInfo(ToBankInfo toBankInfo) {
        this.toBankInfo = toBankInfo;
    }

    public PayeeInfo getPayeeInfo() {
        return payeeInfo;
    }

    public void setPayeeInfo(PayeeInfo payeeInfo) {
        this.payeeInfo = payeeInfo;
    }

    public FeeInfo getFeeInfo() {
        return feeInfo;
    }

    public void setFeeInfo(FeeInfo feeInfo) {
        this.feeInfo = feeInfo;
    }

    public ApplicantInfo getApplicantInfo() {
        return applicantInfo;
    }

    public void setApplicantInfo(ApplicantInfo applicantInfo) {
        this.applicantInfo = applicantInfo;
    }

    public String getMetaJson() {
        return metaJson;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }
}
