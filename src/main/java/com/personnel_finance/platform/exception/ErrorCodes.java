package com.personnel_finance.platform.exception;

public final class ErrorCodes {

    private ErrorCodes() {
    }

    // Common
    public static final ErrorCode INTERNAL_ERROR = new ErrorCode("PF-0000", "Internal server error");

    public static final ErrorCode VALIDATION_ERROR = new ErrorCode("PF-0001", "Validation failed");

    public static final ErrorCode RESOURCE_NOT_FOUND = new ErrorCode("PF-0002", "Resource not found");

    public static final ErrorCode DUPLICATE_RESOURCE = new ErrorCode("PF-0003", "Duplicate resource");

    public static final ErrorCode MALFORMED_REQUEST = new ErrorCode("PF-0004", "Malformed request");

    public static final ErrorCode UNAUTHORIZED = new ErrorCode("PF-0005", "Unauthorized");

    public static final ErrorCode FORBIDDEN = new ErrorCode("PF-0006", "Forbidden");

}