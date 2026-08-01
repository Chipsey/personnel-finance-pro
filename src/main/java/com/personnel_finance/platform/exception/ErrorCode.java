package com.personnel_finance.platform.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    INTERNAL_ERROR("PF-0000", "Unexpected system error"),

    RESOURCE_NOT_FOUND("PF-0001", "Requested resource not found"),

    DUPLICATE_RESOURCE("PF-0002", "Resource already exists"),

    VALIDATION_ERROR("PF-0003", "Validation failed"),

    ASSET_CATEGORY_NOT_FOUND("PF-1001", "Asset category not found"),

    ASSET_CATEGORY_ALREADY_EXISTS("PF-1002", "Asset category already exists");

    private final String code;

    private final String message;

}