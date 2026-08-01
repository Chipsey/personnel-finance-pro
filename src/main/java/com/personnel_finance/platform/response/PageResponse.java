package com.personnel_finance.platform.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

/**
 * Generic paginated response.
 *
 * @param <T> item type
 */
@Getter
@Builder
public class PageResponse<T> {

    private final List<T> content;

    private final int page;

    private final int size;

    private final long totalElements;

    private final int totalPages;

    private final boolean first;

    private final boolean last;

}