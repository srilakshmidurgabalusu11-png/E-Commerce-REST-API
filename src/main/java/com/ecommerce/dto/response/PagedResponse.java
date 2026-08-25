package com.ecommerce.dto.response;

import java.util.List;

public class PagedResponse<T> {
    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean isLast;

    public PagedResponse() {
    }

    public PagedResponse(List<T> content, int pageNumber, int pageSize, long totalElements, int totalPages, boolean isLast) {
        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.isLast = isLast;
    }

    public static <T> PagedResponseBuilder<T> builder() {
        return new PagedResponseBuilder<>();
    }

    public static class PagedResponseBuilder<T> {
        private List<T> content;
        private int pageNumber;
        private int pageSize;
        private long totalElements;
        private int totalPages;
        private boolean isLast;

        public PagedResponseBuilder<T> content(List<T> content) { this.content = content; return this; }
        public PagedResponseBuilder<T> pageNumber(int pageNumber) { this.pageNumber = pageNumber; return this; }
        public PagedResponseBuilder<T> pageSize(int pageSize) { this.pageSize = pageSize; return this; }
        public PagedResponseBuilder<T> totalElements(long totalElements) { this.totalElements = totalElements; return this; }
        public PagedResponseBuilder<T> totalPages(int totalPages) { this.totalPages = totalPages; return this; }
        public PagedResponseBuilder<T> isLast(boolean isLast) { this.isLast = isLast; return this; }

        public PagedResponse<T> build() {
            return new PagedResponse<>(content, pageNumber, pageSize, totalElements, totalPages, isLast);
        }
    }

    public List<T> getContent() { return content; }
    public void setContent(List<T> content) { this.content = content; }
    public int getPageNumber() { return pageNumber; }
    public void setPageNumber(int pageNumber) { this.pageNumber = pageNumber; }
    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }
    public long getTotalElements() { return totalElements; }
    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }
    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
    public boolean isLast() { return isLast; }
    public void setLast(boolean last) { isLast = last; }
}
