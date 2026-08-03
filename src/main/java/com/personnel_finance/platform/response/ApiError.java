package com.personnel_finance.platform.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents a single API error.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiError {

    /**
     * Application error code.
     */
    private String code;

    /**
     * Field related to the error.
     */
    private String field;

    /**
     * Human-readable message.
     */
    private String message;

    private Object rejectedValue;

}