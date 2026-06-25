package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

public class NextBankAccountSignResult {

    private NextBankPageable pageable;

    private List<NextBankAccount> accountList;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankAccount> getAccountList() {
        return accountList;
    }

    public void setAccountList(List<NextBankAccount> accountList) {
        this.accountList = accountList;
    }
}
