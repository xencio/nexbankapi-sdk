package com.xencio.nextbankapi.sdk.v2.model;

public class NextBankCustomerResult {

    private String customerCode;

    public NextBankCustomerResult() {
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    @Override
    public String toString() {
        return "NextBankCustomer{" +
                "customerCode='" + customerCode + '\'' +
                '}';
    }
}
