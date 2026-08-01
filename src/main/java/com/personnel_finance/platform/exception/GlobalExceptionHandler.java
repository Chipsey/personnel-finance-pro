package com.personnel_finance.platform.exception;

import com.personnel_finance.platform.response.ApiError;
import com.personnel_finance.platform.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handle(ResourceNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.failure(
                        ex.getMessage(),
                        List.of(
                                ApiError.builder()
                                        .code(ex.getErrorCode().getCode())
                                        .message(ex.getMessage())
                                        .build()
                        )
                ));

    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponse<Void>> handle(DuplicateResourceException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.failure(
                        ex.getMessage(),
                        List.of(
                                ApiError.builder()
                                        .code(ex.getErrorCode().getCode())
                                        .message(ex.getMessage())
                                        .build()
                        )
                ));

    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<Void>> handle(ValidationException ex) {

        return ResponseEntity.badRequest()
                .body(ApiResponse.failure(
                        ex.getMessage(),
                        List.of(
                                ApiError.builder()
                                        .code(ex.getErrorCode().getCode())
                                        .message(ex.getMessage())
                                        .build()
                        )
                ));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handle(Exception ex) {

        return ResponseEntity.internalServerError()
                .body(ApiResponse.failure(
                        ex.getMessage(),
                        List.of(
                                ApiError.builder()
                                        .code(ErrorCode.INTERNAL_ERROR.getCode())
                                        .message(ex.getMessage())
                                        .build()
                        )
                ));

    }

}