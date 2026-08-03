package com.personnel_finance.platform.pagination;

import com.personnel_finance.platform.pagination.request.PagedRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class PageableFactory {

    private PageableFactory() {
    }

    public static Pageable from(PagedRequest request) {

        Sort sort = request.getDirection() == com.personnel_finance.platform.pagination.enums.SortDirection.ASC
                ? Sort.by(request.getSortBy()).ascending()
                : Sort.by(request.getSortBy()).descending();

        return org.springframework.data.domain.PageRequest.of(
                request.getPage(),
                request.getSize(),
                sort);

    }

}