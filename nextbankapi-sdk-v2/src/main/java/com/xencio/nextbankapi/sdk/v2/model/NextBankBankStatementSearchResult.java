package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

public class NextBankBankStatementSearchResult {

    private NextBankPageable pageable;

    private List<NextBankStatement> records;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankStatement> getRecords() {
        return records;
    }

    public void setRecords(List<NextBankStatement> records) {
        this.records = records;
    }
}
