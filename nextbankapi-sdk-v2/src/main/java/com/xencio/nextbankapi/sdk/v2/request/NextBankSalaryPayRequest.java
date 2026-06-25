package com.xencio.nextbankapi.sdk.v2.request;

import cn.hutool.core.util.StrUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankSalaryPayResponse;

import java.io.Serializable;
import java.util.List;

/**
 * 代发接口
 * 对应接口：/api/v2/payment/salaryPay
 *
 * @author sunjinhang
 * @since 2026-06-03 10:57
 */
public class NextBankSalaryPayRequest extends NextBankRequest<NextBankSalaryPayResponse> {

    /**
     * 外部交易流水号，业务唯一编号，长度<=100
     */
    private String businessTransNo;

    /**
     * 付款账号，中间不要有"空格"
     */
    private String fromAccountNo;

    /**
     * 付款账户名称
     */
    private String fromAccountName;

    /**
     * 用途，不传默认工资
     */
    private String purpose;

    /**
     * 跨行标识，0 - 本行, 1 - 他行
     */
    private String crossBank;

    /**
     * 扩展信息域
     */
    private MetaJson metaJson;

    /**
     * 列表信息域，最大5000
     */
    private List<SalaryPayItem> list;

    // ========== 扩展信息域 ==========

    public static class MetaJson implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 建行代发专用：工资代发项目编号，付款账号为建行需传
         */
        private String salaryBillCode;

        /**
         * 建行代发专用：工资代发项目名称，付款账号为建行需传
         */
        private String salaryBillName;

        /**
         * 农行代发专用：合约账号，付款账号为农行，且为跨行付款时需传
         */
        private String salaryContractNo;

        /**
         * 中信银行或交通银行代发专用，代发年月，格式 YYYYMM
         */
        private String salaryYearMonth;

        public String getSalaryBillCode() {
            return salaryBillCode;
        }

        public void setSalaryBillCode(String salaryBillCode) {
            this.salaryBillCode = salaryBillCode;
        }

        public String getSalaryBillName() {
            return salaryBillName;
        }

        public void setSalaryBillName(String salaryBillName) {
            this.salaryBillName = salaryBillName;
        }

        public String getSalaryContractNo() {
            return salaryContractNo;
        }

        public void setSalaryContractNo(String salaryContractNo) {
            this.salaryContractNo = salaryContractNo;
        }

        public String getSalaryYearMonth() {
            return salaryYearMonth;
        }

        public void setSalaryYearMonth(String salaryYearMonth) {
            this.salaryYearMonth = salaryYearMonth;
        }
    }

    // ========== 列表信息域 ==========

    public static class SalaryPayItem implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 外部明细交易流水号，业务方维度全局唯一，≤100
         */
        private String itemTransNo;

        /**
         * 收款账号
         */
        private String toAccountNo;

        /**
         * 收款账户名称
         */
        private String toAccountName;

        /**
         * 转账金额，单位（元），保留两位小数
         */
        private String payAmount;

        /**
         * 收款账户开户行支行号
         */
        private String toBankNo;

        /**
         * 收款账户开户行银行名称或支行名称
         */
        private String toBankName;

        /**
         * 附言
         */
        private String itemPostscript;

        public String getItemTransNo() {
            return itemTransNo;
        }

        public void setItemTransNo(String itemTransNo) {
            this.itemTransNo = itemTransNo;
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

        public String getPayAmount() {
            return payAmount;
        }

        public void setPayAmount(String payAmount) {
            this.payAmount = payAmount;
        }

        public String getToBankNo() {
            return toBankNo;
        }

        public void setToBankNo(String toBankNo) {
            this.toBankNo = toBankNo;
        }

        public String getToBankName() {
            return toBankName;
        }

        public void setToBankName(String toBankName) {
            this.toBankName = toBankName;
        }

        public String getItemPostscript() {
            return itemPostscript;
        }

        public void setItemPostscript(String itemPostscript) {
            this.itemPostscript = itemPostscript;
        }
    }

    public NextBankSalaryPayRequest() {
        setApiPath("/api/v2/payment/salaryPay");
        setHttpMethod("POST");
        setResponseClass(NextBankSalaryPayResponse.class);
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        addIfNotBlank(params, "businessTransNo", businessTransNo);
        addIfNotBlank(params, "fromAccountNo", fromAccountNo);
        addIfNotBlank(params, "fromAccountName", fromAccountName);
        addIfNotBlank(params, "purpose", purpose);
        addIfNotBlank(params, "crossBank", crossBank);

        if (metaJson != null) {
            JsonObject o = new JsonObject();
            addIfNotBlank(o, "salaryBillCode", metaJson.getSalaryBillCode());
            addIfNotBlank(o, "salaryBillName", metaJson.getSalaryBillName());
            addIfNotBlank(o, "salaryContractNo", metaJson.getSalaryContractNo());
            addIfNotBlank(o, "salaryYearMonth", metaJson.getSalaryYearMonth());
            if (o.size() > 0) {
                params.add("metaJson", o);
            }
        }

        if (list != null && !list.isEmpty()) {
            JsonArray array = new JsonArray();
            for (SalaryPayItem item : list) {
                JsonObject o = new JsonObject();
                addIfNotBlank(o, "itemTransNo", item.getItemTransNo());
                addIfNotBlank(o, "toAccountNo", item.getToAccountNo());
                addIfNotBlank(o, "toAccountName", item.getToAccountName());
                addIfNotBlank(o, "payAmount", item.getPayAmount());
                addIfNotBlank(o, "toBankNo", item.getToBankNo());
                addIfNotBlank(o, "toBankName", item.getToBankName());
                addIfNotBlank(o, "itemPostscript", item.getItemPostscript());
                array.add(o);
            }
            params.add("list", array);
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

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getCrossBank() {
        return crossBank;
    }

    public void setCrossBank(String crossBank) {
        this.crossBank = crossBank;
    }

    public MetaJson getMetaJson() {
        return metaJson;
    }

    public void setMetaJson(MetaJson metaJson) {
        this.metaJson = metaJson;
    }

    public List<SalaryPayItem> getList() {
        return list;
    }

    public void setList(List<SalaryPayItem> list) {
        this.list = list;
    }
}
