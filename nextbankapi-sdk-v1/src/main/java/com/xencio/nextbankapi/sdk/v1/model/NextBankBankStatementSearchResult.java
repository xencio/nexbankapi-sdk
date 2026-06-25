package com.xencio.nextbankapi.sdk.v1.model;

import java.util.List;

public class NextBankBankStatementSearchResult {

    private NextBankPageable pageable;

    private List<NextBankStatement> searchBankStatementList;

    public NextBankPageable getPageable() {
        return pageable;
    }

    public void setPageable(NextBankPageable pageable) {
        this.pageable = pageable;
    }

    public List<NextBankStatement> getSearchBankStatementList() {
        return searchBankStatementList;
    }

    public void setSearchBankStatementList(List<NextBankStatement> searchBankStatementList) {
        this.searchBankStatementList = searchBankStatementList;
    }
}
