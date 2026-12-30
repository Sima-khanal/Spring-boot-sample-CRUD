package com.example.CRUDSpringBootDemo.core.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * PageResponse - generic wrapper for one page of a list API (items plus paging details).
 * Lives in core so every feature (user, book, ...) can reuse it.
 *
 * @param <T> the type of the items in the page
 * @author seemakhanal608@gmail.com
 * @since Dec 28, 2026
 * @version 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> content;

    private int page;

    private int size;

    private long totalElements;

    private int totalPages;

    /**
     * Builds a page response from a Spring Data page.
     *
     * @param page the Spring Data page (already holding DTOs, not entities)
     * @param <T>  the type of the items in the page
     * @return the page response with the items and the paging details
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages());
    }
}
