package com.patrickbp.bookmarker_api.domain;

import org.springframework.stereotype.Component;

@Component
public class BookmarkMapper {


    public BookmarkDTO toDTO(Bookmark bookmarker) {
        BookmarkDTO dto = new BookmarkDTO();
        dto.setId(bookmarker.getId());
        dto.setTitle(bookmarker.getTitle());
        dto.setUrl(bookmarker.getUrl());
        dto.setCreatedAt(bookmarker.getCreatedAt());

        return dto;
    }


}
