package com.personnel_finance.platform.validation;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;

import java.util.function.Supplier;

public abstract class BaseLookupValidator<T extends BaseLookupEntity> {

    protected void validateCodeExists(boolean exists, String code, Supplier<? extends RuntimeException> exceptionSupplier) {

        if (exists) {
            throw exceptionSupplier.get();
        }
    }

}