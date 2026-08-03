package com.personnel_finance.platform.response;

import com.personnel_finance.platform.exception.FieldErrorResponse;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Builder
@Getter
public class ErrorResponse {

    private Instant timestamp;

    private Integer status;

    private String code;

    private String message;

    private String path;

    private List<FieldErrorResponse> errors;

}