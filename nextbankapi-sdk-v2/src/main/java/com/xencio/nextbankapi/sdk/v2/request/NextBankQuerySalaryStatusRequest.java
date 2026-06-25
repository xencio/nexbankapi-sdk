package com.xencio.nextbankapi.sdk.v2.request;

import cn.hutool.core.util.StrUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.xencio.nextbankapi.sdk.v2.request.base.NextBankRequest;
import com.xencio.nextbankapi.sdk.v2.response.NextBankQuerySalaryStatusResponse;

import java.io.Serializable;
import java.util.List;

/**
 * 代发状态查询接口
 * 对应接口：/api/v2/payment/querySalaryStatus
 *
 * @author sunjinhang
 * @since 2026-06-03 10:57
 */
public class NextBankQuerySalaryStatusRequest extends NextBankRequest<NextBankQuerySalaryStatusResponse> {

    /**
     * 外部交易流水号，业务唯一编号，长度<=100
     */
    private String businessTransNo;

    /**
     * 列表信息域，最大5000
     */
    private List<SalaryStatusItem> list;

    // ========== 列表信息域 ==========

    public static class SalaryStatusItem implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 外部明细交易流水号，业务方维度全局唯一，≤100
         */
        private String itemTransNo;

        public String getItemTransNo() {
            return itemTransNo;
        }

        public void setItemTransNo(String itemTransNo) {
            this.itemTransNo = itemTransNo;
        }
    }

    public NextBankQuerySalaryStatusRequest() {
        setApiPath("/api/v2/payment/querySalaryStatus");
        setHttpMethod("POST");
        setResponseClass(NextBankQuerySalaryStatusResponse.class);
    }

    @Override
    public String getRequestBody() {
        JsonObject params = new JsonObject();
        addIfNotBlank(params, "businessTransNo", businessTransNo);

        if (list != null && !list.isEmpty()) {
            JsonArray array = new JsonArray();
            for (SalaryStatusItem item : list) {
                JsonObject o = new JsonObject();
                addIfNotBlank(o, "itemTransNo", item.getItemTransNo());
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

    public List<SalaryStatusItem> getList() {
        return list;
    }

    public void setList(List<SalaryStatusItem> list) {
        this.list = list;
    }
}
