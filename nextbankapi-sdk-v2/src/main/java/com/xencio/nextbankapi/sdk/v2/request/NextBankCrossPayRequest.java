package com.xencio.nextbankapi.sdk.v2.request;

import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankCrossPayResponse;
import cn.hutool.core.util.StrUtil;

import java.io.Serializable;

/**
 * 国际支付（境内外币支付、跨境支付）API请求类
 * 对应接口：/api/v2/payment/crossPay
 */
public class NextBankCrossPayRequest extends NextBankRequest<NextBankCrossPayResponse> {

    /**
     * 外部交易流水号，业务方维度全局唯一 M
     */
    private String businessTransNo;

    /**
     * 付款金额 M
     */
    private String payAmount;

    /**
     * 付款币别 M
     */
    private String payCurrency;

    /**
     * 外汇类型 0:现汇 1:购汇 2:其他 默认0
     */
    private String remitType;

    /**
     * 购汇金额，remitType=1时必填
     */
    private String purchaseAmount;

    /**
     * 本行/他行标志 0:本行 1:他行 M
     */
    private String crossBank;

    /**
     * 同城/异地标志 0:同城 1:异地
     */
    private String crossCity;

    /**
     * 计划付款日期 yyyyMMdd M
     */
    private String scheduleDate;

    /**
     * 是否网银复核 0:直接支付 1:需复核 默认0
     */
    private String bankApprovalFlag;

    /**
     * 付款用途
     */
    private String purpose;

    /**
     * 附言
     */
    private String postscript;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 优先级 1:普通 2:加急 默认1
     */
    private String priority;

    /**
     * 汇款类型 S-T/T:电汇 F-D/D:票汇 L-M/T:信汇 默认S-T/T
     */
    private String remitMethod;

    /**
     * BOP申报标识 0:不申报 1:申报 默认0
     */
    private String eBopFlag;

    /**
     * 忽略BOP校验 传1时忽略
     */
    private String ignoreCheckBop;

    private FromAccountInfo fromAccountInfo;
    private FromBankInfo fromBankInfo;
    private PayerInfo payerInfo;
    private ToAccountInfo toAccountInfo;
    private ToBankInfo toBankInfo;
    private PayeeInfo payeeInfo;
    private FeeInfo feeInfo;
    private ApplicantInfo applicantInfo;
    private EBopInfo eBopInfo;

    /**
     * 扩展字段，JSON字符串格式
     */
    private String metaJson;

    // ========== 付款账户信息域 ==========

    public static class FromAccountInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 付款账号，不能含空格 C
         */
        private String fromAccountNo;

        /**
         * 付款账户名 M
         */
        private String fromAccountName;

        /**
         * 付款账户英文名称
         */
        private String fromAccountEnglishName;

        /**
         * 付款账号币种，payWay=SWIFT时必填 C
         */
        private String fromAccountCurrency;

        /**
         * 付款账户类型 00:对公 01:对私 默认00
         */
        private String fromAccountType;

        public String getFromAccountNo() { return fromAccountNo; }
        public void setFromAccountNo(String fromAccountNo) { this.fromAccountNo = fromAccountNo; }
        public String getFromAccountName() { return fromAccountName; }
        public void setFromAccountName(String fromAccountName) { this.fromAccountName = fromAccountName; }
        public String getFromAccountEnglishName() { return fromAccountEnglishName; }
        public void setFromAccountEnglishName(String fromAccountEnglishName) { this.fromAccountEnglishName = fromAccountEnglishName; }
        public String getFromAccountCurrency() { return fromAccountCurrency; }
        public void setFromAccountCurrency(String fromAccountCurrency) { this.fromAccountCurrency = fromAccountCurrency; }
        public String getFromAccountType() { return fromAccountType; }
        public void setFromAccountType(String fromAccountType) { this.fromAccountType = fromAccountType; }
    }

    // ========== 付款账户开户行信息域 ==========

    public static class FromBankInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 付款方SWIFT/BIC，payWay=SWIFT时必填 C
         */
        private String fromBankSwiftCode;

        /**
         * 付款账号联行号（地方清算专用）
         */
        private String fromBankLocalCode;

        /**
         * 付款银行名称 M
         */
        private String fromBankName;

        /**
         * 付款账号分行代码，三井住友必填 C
         */
        private String fromBankBranchCode;

        /**
         * 付款账户银行分行名
         */
        private String fromBankBranchName;

        /**
         * 付款账户所在国家，payWay=SWIFT时必填 C
         */
        private String fromBankCountry;

        /**
         * 付款账户开户行地址，payWay=SWIFT时必填 C
         */
        private String fromBankAddress;

        public String getFromBankSwiftCode() { return fromBankSwiftCode; }
        public void setFromBankSwiftCode(String fromBankSwiftCode) { this.fromBankSwiftCode = fromBankSwiftCode; }
        public String getFromBankLocalCode() { return fromBankLocalCode; }
        public void setFromBankLocalCode(String fromBankLocalCode) { this.fromBankLocalCode = fromBankLocalCode; }
        public String getFromBankName() { return fromBankName; }
        public void setFromBankName(String fromBankName) { this.fromBankName = fromBankName; }
        public String getFromBankBranchCode() { return fromBankBranchCode; }
        public void setFromBankBranchCode(String fromBankBranchCode) { this.fromBankBranchCode = fromBankBranchCode; }
        public String getFromBankBranchName() { return fromBankBranchName; }
        public void setFromBankBranchName(String fromBankBranchName) { this.fromBankBranchName = fromBankBranchName; }
        public String getFromBankCountry() { return fromBankCountry; }
        public void setFromBankCountry(String fromBankCountry) { this.fromBankCountry = fromBankCountry; }
        public String getFromBankAddress() { return fromBankAddress; }
        public void setFromBankAddress(String fromBankAddress) { this.fromBankAddress = fromBankAddress; }
    }

    // ========== 付款人信息域 ==========

    public static class PayerInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 付款人所在国，payWay=SWIFT时必填 C
         */
        private String fromCountry;

        /**
         * 付款人所在州/省份
         */
        private String fromState;

        /**
         * 付款人城市
         */
        private String fromCity;

        /**
         * 付款方联系地址
         */
        private String fromAddress;

        /**
         * 组织机构代码，fromAccountType=00时必填 C
         */
        private String fromUnitCode;

        /**
         * 个人身份证件号码，fromAccountType=01时必填 C
         */
        private String fromIndividualNo;

        /**
         * 证件类型 00:中国居民个人 01:非中国居民个人，fromAccountType=01时必填 C
         */
        private String fromIndividualType;

        public String getFromCountry() { return fromCountry; }
        public void setFromCountry(String fromCountry) { this.fromCountry = fromCountry; }
        public String getFromState() { return fromState; }
        public void setFromState(String fromState) { this.fromState = fromState; }
        public String getFromCity() { return fromCity; }
        public void setFromCity(String fromCity) { this.fromCity = fromCity; }
        public String getFromAddress() { return fromAddress; }
        public void setFromAddress(String fromAddress) { this.fromAddress = fromAddress; }
        public String getFromUnitCode() { return fromUnitCode; }
        public void setFromUnitCode(String fromUnitCode) { this.fromUnitCode = fromUnitCode; }
        public String getFromIndividualNo() { return fromIndividualNo; }
        public void setFromIndividualNo(String fromIndividualNo) { this.fromIndividualNo = fromIndividualNo; }
        public String getFromIndividualType() { return fromIndividualType; }
        public void setFromIndividualType(String fromIndividualType) { this.fromIndividualType = fromIndividualType; }
    }

    // ========== 收款账户信息域 ==========

    public static class ToAccountInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 收款人账号 M
         */
        private String toAccountNo;

        /**
         * 收款人名称 M
         */
        private String toAccountName;

        /**
         * 收款人账户类型 0:对公 1:对私 M
         */
        private String toAccountType;

        /**
         * 收款币种，payWay=SWIFT时必填 C
         */
        private String toAccountCurrency;

        public String getToAccountNo() { return toAccountNo; }
        public void setToAccountNo(String toAccountNo) { this.toAccountNo = toAccountNo; }
        public String getToAccountName() { return toAccountName; }
        public void setToAccountName(String toAccountName) { this.toAccountName = toAccountName; }
        public String getToAccountType() { return toAccountType; }
        public void setToAccountType(String toAccountType) { this.toAccountType = toAccountType; }
        public String getToAccountCurrency() { return toAccountCurrency; }
        public void setToAccountCurrency(String toAccountCurrency) { this.toAccountCurrency = toAccountCurrency; }
    }

    // ========== 收款账户开户行信息域 ==========

    public static class ToBankInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 收款方SWIFT/BIC
         */
        private String toBankSwiftCode;

        /**
         * 收款行行号/CNAPS，payWay=SWIFT时必填 C
         */
        private String toBankLocalCode;

        /**
         * 收款行分行代码
         */
        private String toBankBranchCode;

        /**
         * 收款行名称
         */
        private String toBankName;

        /**
         * 收款账户所在国，payWay=SWIFT时必填 C
         */
        private String toBankCountry;

        /**
         * 收款账户国家名称
         */
        private String toBankCountryName;

        /**
         * 收款行地址
         */
        private String toBankAddress;

        public String getToBankSwiftCode() { return toBankSwiftCode; }
        public void setToBankSwiftCode(String toBankSwiftCode) { this.toBankSwiftCode = toBankSwiftCode; }
        public String getToBankLocalCode() { return toBankLocalCode; }
        public void setToBankLocalCode(String toBankLocalCode) { this.toBankLocalCode = toBankLocalCode; }
        public String getToBankBranchCode() { return toBankBranchCode; }
        public void setToBankBranchCode(String toBankBranchCode) { this.toBankBranchCode = toBankBranchCode; }
        public String getToBankName() { return toBankName; }
        public void setToBankName(String toBankName) { this.toBankName = toBankName; }
        public String getToBankCountry() { return toBankCountry; }
        public void setToBankCountry(String toBankCountry) { this.toBankCountry = toBankCountry; }
        public String getToBankCountryName() { return toBankCountryName; }
        public void setToBankCountryName(String toBankCountryName) { this.toBankCountryName = toBankCountryName; }
        public String getToBankAddress() { return toBankAddress; }
        public void setToBankAddress(String toBankAddress) { this.toBankAddress = toBankAddress; }
    }

    // ========== 收款人信息域 ==========

    public static class PayeeInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 收款人所在国，payWay=SWIFT时必填 C
         */
        private String toCountry;

        /**
         * 收款人国家名称
         */
        private String toCountryName;

        /**
         * 收款人所在州/省份
         */
        private String toState;

        /**
         * 收款人所在城市
         */
        private String toCity;

        /**
         * 收款人地址，payWay=SWIFT时必填 C
         */
        private String toAddress;

        /**
         * 收款人邮箱
         */
        private String toEmail;

        /**
         * 收款人电话
         */
        private String toPhone;

        public String getToCountry() { return toCountry; }
        public void setToCountry(String toCountry) { this.toCountry = toCountry; }
        public String getToCountryName() { return toCountryName; }
        public void setToCountryName(String toCountryName) { this.toCountryName = toCountryName; }
        public String getToState() { return toState; }
        public void setToState(String toState) { this.toState = toState; }
        public String getToCity() { return toCity; }
        public void setToCity(String toCity) { this.toCity = toCity; }
        public String getToAddress() { return toAddress; }
        public void setToAddress(String toAddress) { this.toAddress = toAddress; }
        public String getToEmail() { return toEmail; }
        public void setToEmail(String toEmail) { this.toEmail = toEmail; }
        public String getToPhone() { return toPhone; }
        public void setToPhone(String toPhone) { this.toPhone = toPhone; }
    }

    // ========== 手续费信息域 ==========

    public static class FeeInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 费用承担方 1:汇款人 2:收款人 3:共同 默认1
         */
        private String feePayer;

        /**
         * 费用交付方式 1:现金 2:支票 3:账户 默认3
         */
        private String feePayType;

        public String getFeePayer() { return feePayer; }
        public void setFeePayer(String feePayer) { this.feePayer = feePayer; }
        public String getFeePayType() { return feePayType; }
        public void setFeePayType(String feePayType) { this.feePayType = feePayType; }
    }

    // ========== 申请人信息域 ==========

    public static class ApplicantInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 申请人姓名，payWay=SWIFT时必填 C
         */
        private String applicantName;

        /**
         * 申请人电话，payWay=SWIFT时必填 C
         */
        private String applicantTel;

        public String getApplicantName() { return applicantName; }
        public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
        public String getApplicantTel() { return applicantTel; }
        public void setApplicantTel(String applicantTel) { this.applicantTel = applicantTel; }
    }

    // ========== BOP 申报信息域 ==========

    public static class EBopInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 付款类型 O:海外外币 D:国内外币 X:跨境人民币 C
         */
        private String paymentType;

        /**
         * 主体标识码/组织机构代码，服务端可自动注入 C
         */
        private String unitCode;

        /**
         * 收款人常驻国家代码 C
         */
        private String residentCountry;

        /**
         * 收款人常驻国家名称，运行时回填
         */
        private String residentCountryName;

        /**
         * 是否保税货物项下付款 Y:是 N:否 C
         */
        private String paymentUnderBondedGoods;

        /**
         * 付款方式 A:预付 P:货到付款 R:退款 O:其他 C
         */
        private String paymentTerm;

        /**
         * 付款性质 X/E/D/A/M/O C
         */
        private String paymentNature;

        /**
         * BOP交易代码1 C
         */
        private String transactionCode1;

        /**
         * 交易备注1
         */
        private String transactionRemark1;

        /**
         * 金额1 C
         */
        private String amount1;

        /**
         * 币种1 C
         */
        private String currency1;

        /**
         * BOP交易代码2
         */
        private String transactionCode2;

        /**
         * 交易备注2
         */
        private String transactionRemark2;

        /**
         * 金额2
         */
        private String amount2;

        /**
         * 币种2
         */
        private String currency2;

        /**
         * 合同号，保税货物项下付款时必填 C
         */
        private String contractNo;

        /**
         * 发票编号，保税货物项下付款时必填 C
         */
        private String invoiceNo;

        /**
         * 备案号/安全批准号/参考号
         */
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

    public NextBankCrossPayRequest() {
        setApiPath("/api/v2/payment/crossPay");
        setHttpMethod("POST");
        setResponseClass(NextBankCrossPayResponse.class);
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        addIfNotBlank(params, "businessTransNo", businessTransNo);
        addIfNotBlank(params, "payAmount", payAmount);
        addIfNotBlank(params, "payCurrency", payCurrency);
        addIfNotBlank(params, "remitType", remitType);
        addIfNotBlank(params, "purchaseAmount", purchaseAmount);
        addIfNotBlank(params, "crossBank", crossBank);
        addIfNotBlank(params, "crossCity", crossCity);
        addIfNotBlank(params, "scheduleDate", scheduleDate);
        addIfNotBlank(params, "bankApprovalFlag", bankApprovalFlag);
        addIfNotBlank(params, "purpose", purpose);
        addIfNotBlank(params, "postscript", postscript);
        addIfNotBlank(params, "summary", summary);
        addIfNotBlank(params, "priority", priority);
        addIfNotBlank(params, "remitMethod", remitMethod);
        addIfNotBlank(params, "eBopFlag", eBopFlag);
        addIfNotBlank(params, "ignoreCheckBop", ignoreCheckBop);
        addIfNotBlank(params, "metaJson", metaJson);

        if (fromAccountInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "fromAccountNo", fromAccountInfo.getFromAccountNo());
            addIfNotBlank(o, "fromAccountName", fromAccountInfo.getFromAccountName());
            addIfNotBlank(o, "fromAccountEnglishName", fromAccountInfo.getFromAccountEnglishName());
            addIfNotBlank(o, "fromAccountCurrency", fromAccountInfo.getFromAccountCurrency());
            addIfNotBlank(o, "fromAccountType", fromAccountInfo.getFromAccountType());
            if (o.size() > 0) params.add("fromAccountInfo", o);
        }
        if (fromBankInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "fromBankSwiftCode", fromBankInfo.getFromBankSwiftCode());
            addIfNotBlank(o, "fromBankLocalCode", fromBankInfo.getFromBankLocalCode());
            addIfNotBlank(o, "fromBankName", fromBankInfo.getFromBankName());
            addIfNotBlank(o, "fromBankBranchCode", fromBankInfo.getFromBankBranchCode());
            addIfNotBlank(o, "fromBankBranchName", fromBankInfo.getFromBankBranchName());
            addIfNotBlank(o, "fromBankCountry", fromBankInfo.getFromBankCountry());
            addIfNotBlank(o, "fromBankAddress", fromBankInfo.getFromBankAddress());
            if (o.size() > 0) params.add("fromBankInfo", o);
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
            if (o.size() > 0) params.add("payerInfo", o);
        }
        if (toAccountInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toAccountNo", toAccountInfo.getToAccountNo());
            addIfNotBlank(o, "toAccountName", toAccountInfo.getToAccountName());
            addIfNotBlank(o, "toAccountType", toAccountInfo.getToAccountType());
            addIfNotBlank(o, "toAccountCurrency", toAccountInfo.getToAccountCurrency());
            if (o.size() > 0) params.add("toAccountInfo", o);
        }
        if (toBankInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toBankSwiftCode", toBankInfo.getToBankSwiftCode());
            addIfNotBlank(o, "toBankLocalCode", toBankInfo.getToBankLocalCode());
            addIfNotBlank(o, "toBankBranchCode", toBankInfo.getToBankBranchCode());
            addIfNotBlank(o, "toBankName", toBankInfo.getToBankName());
            addIfNotBlank(o, "toBankCountry", toBankInfo.getToBankCountry());
            addIfNotBlank(o, "toBankCountryName", toBankInfo.getToBankCountryName());
            addIfNotBlank(o, "toBankAddress", toBankInfo.getToBankAddress());
            if (o.size() > 0) params.add("toBankInfo", o);
        }
        if (payeeInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "toCountry", payeeInfo.getToCountry());
            addIfNotBlank(o, "toCountryName", payeeInfo.getToCountryName());
            addIfNotBlank(o, "toState", payeeInfo.getToState());
            addIfNotBlank(o, "toCity", payeeInfo.getToCity());
            addIfNotBlank(o, "toAddress", payeeInfo.getToAddress());
            addIfNotBlank(o, "toEmail", payeeInfo.getToEmail());
            addIfNotBlank(o, "toPhone", payeeInfo.getToPhone());
            if (o.size() > 0) params.add("payeeInfo", o);
        }
        if (feeInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "feePayer", feeInfo.getFeePayer());
            addIfNotBlank(o, "feePayType", feeInfo.getFeePayType());
            if (o.size() > 0) params.add("feeInfo", o);
        }
        if (applicantInfo != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "applicantName", applicantInfo.getApplicantName());
            addIfNotBlank(o, "applicantTel", applicantInfo.getApplicantTel());
            if (o.size() > 0) params.add("applicantInfo", o);
        }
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

    // ========== getters/setters ==========

    public String getBusinessTransNo() { return businessTransNo; }
    public void setBusinessTransNo(String businessTransNo) { this.businessTransNo = businessTransNo; }
    public String getPayAmount() { return payAmount; }
    public void setPayAmount(String payAmount) { this.payAmount = payAmount; }
    public String getPayCurrency() { return payCurrency; }
    public void setPayCurrency(String payCurrency) { this.payCurrency = payCurrency; }
    public String getRemitType() { return remitType; }
    public void setRemitType(String remitType) { this.remitType = remitType; }
    public String getPurchaseAmount() { return purchaseAmount; }
    public void setPurchaseAmount(String purchaseAmount) { this.purchaseAmount = purchaseAmount; }
    public String getCrossBank() { return crossBank; }
    public void setCrossBank(String crossBank) { this.crossBank = crossBank; }
    public String getCrossCity() { return crossCity; }
    public void setCrossCity(String crossCity) { this.crossCity = crossCity; }
    public String getScheduleDate() { return scheduleDate; }
    public void setScheduleDate(String scheduleDate) { this.scheduleDate = scheduleDate; }
    public String getBankApprovalFlag() { return bankApprovalFlag; }
    public void setBankApprovalFlag(String bankApprovalFlag) { this.bankApprovalFlag = bankApprovalFlag; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public String getPostscript() { return postscript; }
    public void setPostscript(String postscript) { this.postscript = postscript; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getRemitMethod() { return remitMethod; }
    public void setRemitMethod(String remitMethod) { this.remitMethod = remitMethod; }
    public String geteBopFlag() { return eBopFlag; }
    public void seteBopFlag(String eBopFlag) { this.eBopFlag = eBopFlag; }
    public String getIgnoreCheckBop() { return ignoreCheckBop; }
    public void setIgnoreCheckBop(String ignoreCheckBop) { this.ignoreCheckBop = ignoreCheckBop; }
    public FromAccountInfo getFromAccountInfo() { return fromAccountInfo; }
    public void setFromAccountInfo(FromAccountInfo fromAccountInfo) { this.fromAccountInfo = fromAccountInfo; }
    public FromBankInfo getFromBankInfo() { return fromBankInfo; }
    public void setFromBankInfo(FromBankInfo fromBankInfo) { this.fromBankInfo = fromBankInfo; }
    public PayerInfo getPayerInfo() { return payerInfo; }
    public void setPayerInfo(PayerInfo payerInfo) { this.payerInfo = payerInfo; }
    public ToAccountInfo getToAccountInfo() { return toAccountInfo; }
    public void setToAccountInfo(ToAccountInfo toAccountInfo) { this.toAccountInfo = toAccountInfo; }
    public ToBankInfo getToBankInfo() { return toBankInfo; }
    public void setToBankInfo(ToBankInfo toBankInfo) { this.toBankInfo = toBankInfo; }
    public PayeeInfo getPayeeInfo() { return payeeInfo; }
    public void setPayeeInfo(PayeeInfo payeeInfo) { this.payeeInfo = payeeInfo; }
    public FeeInfo getFeeInfo() { return feeInfo; }
    public void setFeeInfo(FeeInfo feeInfo) { this.feeInfo = feeInfo; }
    public ApplicantInfo getApplicantInfo() { return applicantInfo; }
    public void setApplicantInfo(ApplicantInfo applicantInfo) { this.applicantInfo = applicantInfo; }
    public EBopInfo geteBopInfo() { return eBopInfo; }
    public void seteBopInfo(EBopInfo eBopInfo) { this.eBopInfo = eBopInfo; }
    public String getMetaJson() { return metaJson; }
    public void setMetaJson(String metaJson) { this.metaJson = metaJson; }
}
