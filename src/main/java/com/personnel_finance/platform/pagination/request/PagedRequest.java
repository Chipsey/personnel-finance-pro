package com.personnel_finance.platform.pagination.request;

import com.personnel_finance.platform.pagination.enums.SortDirection;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PagedRequest {

    @Min(0)
    private Integer page = 0;

    @Min(1)
    @Max(100)
    private Integer size = 20;

    private String sortBy = "createdAt";

    private SortDirection direction = SortDirection.DESC;

}