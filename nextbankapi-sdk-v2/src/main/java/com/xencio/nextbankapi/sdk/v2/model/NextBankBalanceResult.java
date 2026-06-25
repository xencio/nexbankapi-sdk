package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

public class NextBankBalanceResult {

    private NextBankPageable pageable;

    private List<NextBankAccountBalance> records;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankAccountBalance> getRecords() {
        return records;
    }

    public void setRecords(List<NextBankAccountBalance> records) {
        this.records = records;
    }
}
