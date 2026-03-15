package com.dirijable.userservice.dto.pagination;

import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse<T>(
        Metadata metadata,
        List<T> content
) {
    public record Metadata(
            int page,
            int size,
            int totalPages,
            long totalElements
    ) {
    }

    public static <T> PageResponse<T> of(Page<T> page) {
        Metadata metadata = new Metadata(
                page.getNumber(), page.getSize(), page.getTotalPages(), page.getTotalElements()
        );
        return new PageResponse<>(metadata, page.getContent());
    }
}
