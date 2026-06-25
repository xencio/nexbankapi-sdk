package com.xencio.nextbankapi.sdk.v1.model;

/**
 * 分页信息类
 * 包含分页相关的属性信息
 */
public class NextBankPageable {
    
    private Integer exportMaxRows;
    private Boolean hasNext;
    private Boolean hasPre;
    private Boolean isFirst;
    private Boolean isLast;
    private Integer pageNow;
    private Integer pageSize;
    private Integer startPos;
    private Integer totalCount;
    private Integer totalPageCount;

    public NextBankPageable() {
    }

    public Integer getExportMaxRows() {
        return exportMaxRows;
    }

    public void setExportMaxRows(Integer exportMaxRows) {
        this.exportMaxRows = exportMaxRows;
    }

    public Boolean getHasNext() {
        return hasNext;
    }

    public void setHasNext(Boolean hasNext) {
        this.hasNext = hasNext;
    }

    public Boolean getHasPre() {
        return hasPre;
    }

    public void setHasPre(Boolean hasPre) {
        this.hasPre = hasPre;
    }

    public Boolean getFirst() {
        return isFirst;
    }

    public void setFirst(Boolean first) {
        isFirst = first;
    }

    public Boolean getLast() {
        return isLast;
    }

    public void setLast(Boolean last) {
        isLast = last;
    }

    public Integer getPageNow() {
        return pageNow;
    }

    public void setPageNow(Integer pageNow) {
        this.pageNow = pageNow;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getStartPos() {
        return startPos;
    }

    public void setStartPos(Integer startPos) {
        this.startPos = startPos;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getTotalPageCount() {
        return totalPageCount;
    }

    public void setTotalPageCount(Integer totalPageCount) {
        this.totalPageCount = totalPageCount;
    }

    @Override
    public String toString() {
        return "NextBankPageable{" +
                "exportMaxRows=" + exportMaxRows +
                ", hasNext=" + hasNext +
                ", hasPre=" + hasPre +
                ", isFirst=" + isFirst +
                ", isLast=" + isLast +
                ", pageNow=" + pageNow +
                ", pageSize=" + pageSize +
                ", startPos=" + startPos +
                ", totalCount=" + totalCount +
                ", totalPageCount=" + totalPageCount +
                '}';
    }
}