package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

public class NextBankQueryMatchedRelationResult {

    private NextBankPageable pageable;

    private List<NextBankQueryMatchedRelation> records;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankQueryMatchedRelation> getRecords() {
        return records;
    }

    public void setRecords(List<NextBankQueryMatchedRelation> records) {
        this.records = records;
    }
}
