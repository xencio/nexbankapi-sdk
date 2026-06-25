package com.xencio.nextbankapi.sdk.v2.model;

public class NextBankBranch {

    private String code;

    private String name;

    private String headName;

    private String headOfficeName;

    private String headCode;

    private String kindCode;

    private String areaCode;

    private String areaName;

    private String province;

    private String updateTime;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    public String getHeadOfficeName() {
        return headOfficeName;
    }

    public void setHeadOfficeName(String headOfficeName) {
        this.headOfficeName = headOfficeName;
    }

    public String getHeadCode() {
        return headCode;
    }

    public void setHeadCode(String headCode) {
        this.headCode = headCode;
    }

    public String getKindCode() {
        return kindCode;
    }

    public void setKindCode(String kindCode) {
        this.kindCode = kindCode;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public NextBankBranch() {
    }

    @Override
    public String toString() {
        return "NextBankBranchResult{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", headName='" + headName + '\'' +
                ", headOfficeName='" + headOfficeName + '\'' +
                ", headCode='" + headCode + '\'' +
                ", kindCode='" + kindCode + '\'' +
                ", areaCode='" + areaCode + '\'' +
                ", areaName='" + areaName + '\'' +
                ", province='" + province + '\'' +
                ", updateTime='" + updateTime + '\'' +
                '}';
    }
}
