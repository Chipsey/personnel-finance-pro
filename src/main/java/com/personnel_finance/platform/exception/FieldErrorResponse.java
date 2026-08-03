package com.personnel_finance.platform.exception;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class FieldErrorResponse {

    private String field;

    private String message;

}
