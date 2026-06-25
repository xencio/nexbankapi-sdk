package com.xencio.nextbankapi.sdk.v1.model;

import java.util.List;

public class NextBankBalanceResult {

    private NextBankPageable pageable;

    private List<NextBankAccountBalance> list;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankAccountBalance> getList() {
        return list;
    }

    public void setList(List<NextBankAccountBalance> list) {
        this.list = list;
    }
}
