package com.personnel_finance.platform.exception;

import java.util.UUID;

public final class ExceptionFactory {

    private ExceptionFactory() {
    }

    public static ResourceNotFoundException assetCategoryNotFound(UUID uuid) {

        return new ResourceNotFoundException(
                ErrorCode.ASSET_CATEGORY_NOT_FOUND,
                "Asset Category not found : " + uuid
        );

    }

    public static DuplicateResourceException assetCategoryAlreadyExists(String code) {

        return new DuplicateResourceException(
                ErrorCode.ASSET_CATEGORY_ALREADY_EXISTS,
                "Asset Category already exists : " + code
        );

    }

}