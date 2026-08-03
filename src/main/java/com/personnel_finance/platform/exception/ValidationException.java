package com.personnel_finance.platform.exception;

import org.springframework.http.HttpStatus;

public class ValidationException extends BusinessException {

    public ValidationException(String message) {
        super(HttpStatus.BAD_REQUEST, ErrorCodes.VALIDATION_ERROR, message);
    }

}