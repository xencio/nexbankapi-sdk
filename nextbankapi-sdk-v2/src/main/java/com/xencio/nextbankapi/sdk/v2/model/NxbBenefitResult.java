package com.xencio.nextbankapi.sdk.v2.model;

/**
 * @author sunjinhang
 * @since 2026-06-01 15:14
 */
public class NxbBenefitResult {
    /**
     * 服务到期日
     */
    private Integer serviceEndDateId;

    /**
     * 直连账户总额度
     */
    private Integer directAccountTotalQuota;

    /**
     * 直连账户剩余额度
     */
    private Integer directAccountRemainingQuota;

    /**
     * 服务剩余天数
     */
    private Integer serviceRemainingDays;

    /**
     * 服务类型
     * FREE - 免费用户
     * TRIAL - 试用用户
     * REGULAR - 正式用户
     * EXPIRED - 到期用户
     */
    private String serviceType;

    /**
     * 服务缓冲期天数
     */
    private Integer serviceBufferDays;

    public Integer getServiceEndDateId() {
        return serviceEndDateId;
    }

    public void setServiceEndDateId(Integer serviceEndDateId) {
        this.serviceEndDateId = serviceEndDateId;
    }

    public Integer getDirectAccountTotalQuota() {
        return directAccountTotalQuota;
    }

    public void setDirectAccountTotalQuota(Integer directAccountTotalQuota) {
        this.directAccountTotalQuota = directAccountTotalQuota;
    }

    public Integer getDirectAccountRemainingQuota() {
        return directAccountRemainingQuota;
    }

    public void setDirectAccountRemainingQuota(Integer directAccountRemainingQuota) {
        this.directAccountRemainingQuota = directAccountRemainingQuota;
    }

    public Integer getServiceRemainingDays() {
        return serviceRemainingDays;
    }

    public void setServiceRemainingDays(Integer serviceRemainingDays) {
        this.serviceRemainingDays = serviceRemainingDays;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public Integer getServiceBufferDays() {
        return serviceBufferDays;
    }

    public void setServiceBufferDays(Integer serviceBufferDays) {
        this.serviceBufferDays = serviceBufferDays;
    }
}
