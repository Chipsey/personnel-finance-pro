package com.personnel_finance.platform.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;
    private final HttpStatus status;

    protected BusinessException(HttpStatus status, ErrorCode errorCode) {
        super(errorCode.message());
        this.status = status;
        this.errorCode = errorCode;
    }

    protected BusinessException(HttpStatus status, ErrorCode errorCode, String message) {
        super(message);
        this.status = status;
        this.errorCode = errorCode;
    }

}