package com.personnel_finance.platform.response;

import com.personnel_finance.platform.context.RequestContext;
import com.personnel_finance.platform.context.RequestContextHolder;
import lombok.Builder;
import lombok.Getter;

import java.util.Collections;
import java.util.List;

/**
 * Standard API response wrapper.
 *
 * @param <T> response payload
 */
@Getter
@Builder
public class ApiResponse<T> {

    private final boolean success;

    private final String message;

    private final String correlationId;

    private final T data;

    @Builder.Default
    private final List<ApiError> errors = Collections.emptyList();

    /**
     * Creates a successful response.
     */
    public static <T> ApiResponse<T> success(String message, T data) {

        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .correlationId(currentCorrelationId())
                .data(data)
                .build();

    }

    /**
     * Creates a successful response without data.
     */
    public static ApiResponse<Void> success(String message) {

        return ApiResponse.<Void>builder()
                .success(true)
                .message(message)
                .correlationId(currentCorrelationId())
                .build();

    }

    /**
     * Creates an error response.
     */
    public static ApiResponse<Void> failure(
            String message,
            List<ApiError> errors) {

        return ApiResponse.<Void>builder()
                .success(false)
                .message(message)
                .correlationId(currentCorrelationId())
                .errors(errors)
                .build();

    }

    private static String currentCorrelationId() {

        RequestContext context = RequestContextHolder.get();

        if (context == null || context.getCorrelationId() == null) {
            return null;
        }

        return context.getCorrelationId().toString();

    }

}