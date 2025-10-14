package com.patrickbp.bookmarker_api.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Setter
@Getter
public class BookmarksDTO {
    private List<BookmarkDTO> data;
    private int totalElements;
    private int totalPages;
    private int currentPage;
    private boolean hasNext;
    private boolean hasPrevious;
    @JsonProperty("isFirst")
    private boolean isFirst;
    @JsonProperty("isLast")
    private boolean isLast;

    public BookmarksDTO(Page<BookmarkDTO> bookmarkerPage) {
        this.setData(bookmarkerPage.getContent());
        this.setTotalElements(bookmarkerPage.getNumberOfElements());
        this.setTotalPages(bookmarkerPage.getTotalPages());
        this.setCurrentPage(bookmarkerPage.getNumber());
        this.setHasNext(bookmarkerPage.hasNext());
        this.setHasPrevious(bookmarkerPage.hasPrevious());
        this.setFirst(bookmarkerPage.isFirst());
        this.setLast(bookmarkerPage.isLast());
    }
}
