package com.personnel_finance.platform.exception;

import com.personnel_finance.platform.response.ApiError;
import com.personnel_finance.platform.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException ex) {

        HttpStatus status = resolveHttpStatus(ex);

        return buildResponse(status, ex);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(MethodArgumentNotValidException ex) {

        List<ApiError> errors = ex.getBindingResult().getFieldErrors().stream().map(this::toApiError).toList();

        return ResponseEntity.badRequest().body(ApiResponse.failure(ErrorCodes.VALIDATION_ERROR.message(), errors));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleMalformedRequest(HttpMessageNotReadableException ex) {

        log.warn("Malformed request body.", ex);

        ApiError error = ApiError.builder().code(ErrorCodes.MALFORMED_REQUEST.code()).message(ErrorCodes.MALFORMED_REQUEST.message()).build();

        return ResponseEntity.badRequest().body(ApiResponse.failure(ErrorCodes.MALFORMED_REQUEST.message(), List.of(error)));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnhandledException(Exception ex) {

        log.error("Unhandled exception occurred.", ex);

        ApiError error = ApiError.builder().code(ErrorCodes.INTERNAL_ERROR.code()).message(ErrorCodes.INTERNAL_ERROR.message()).build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.failure(ErrorCodes.INTERNAL_ERROR.message(), List.of(error)));
    }

    private ResponseEntity<ApiResponse<Void>> buildResponse(HttpStatus status, BusinessException exception) {

        ApiError error = ApiError.builder().code(exception.getErrorCode().code()).message(exception.getMessage()).build();

        return ResponseEntity.status(status).body(ApiResponse.failure(exception.getMessage(), List.of(error)));
    }

    private ApiError toApiError(FieldError fieldError) {

        return ApiError.builder().code(ErrorCodes.VALIDATION_ERROR.code()).field(fieldError.getField()).message(fieldError.getDefaultMessage()).rejectedValue(fieldError.getRejectedValue()).build();
    }

    private HttpStatus resolveHttpStatus(BusinessException exception) {

        return switch (exception) {
            case ResourceNotFoundException ignored -> HttpStatus.NOT_FOUND;
            case DuplicateResourceException ignored -> HttpStatus.CONFLICT;
            case ValidationException ignored -> HttpStatus.BAD_REQUEST;
            case UnauthorizedException ignored -> HttpStatus.UNAUTHORIZED;
            case ForbiddenException ignored -> HttpStatus.FORBIDDEN;
            default -> HttpStatus.BAD_REQUEST;
        };
    }

}