package com.patrickbp.bookmarker_api.api;

import com.patrickbp.bookmarker_api.domain.BookmarkerService;
import com.patrickbp.bookmarker_api.domain.BookmarksDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookmarks")
@RequiredArgsConstructor
public class BookmarkerController {
    private final BookmarkerService bookmarkerService;

    @GetMapping
    public BookmarksDTO getBookmarks(@RequestParam(name = "page", defaultValue = "1") Integer page) {
        return bookmarkerService.getBookmarks(page);
    }
}
