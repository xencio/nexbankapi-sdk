package com.xencio.nextbankapi.sdk.v2.model;

import java.util.List;

public class NextBankBranchResult {
    private NextBankPageable pageable;

    private List<NextBankBranch> bankBranchList;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankBranch> getBankBranchList() {
        return bankBranchList;
    }

    public void setBankBranchList(List<NextBankBranch> bankBranchList) {
        this.bankBranchList = bankBranchList;
    }
}
