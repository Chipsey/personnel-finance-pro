package com.personnel_finance.platform.exception;

import org.springframework.http.HttpStatus;

public class DuplicateResourceException extends BusinessException {

    public DuplicateResourceException(String resource, Object identifier) {
        super(HttpStatus.CONFLICT, ErrorCodes.DUPLICATE_RESOURCE, resource + " already exists: " + identifier);
    }

}