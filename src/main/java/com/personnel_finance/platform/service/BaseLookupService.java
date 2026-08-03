package com.personnel_finance.platform.service;

import com.personnel_finance.platform.persistence.entity.BaseLookupEntity;

import java.util.List;
import java.util.UUID;

public abstract class BaseLookupService<T extends BaseLookupEntity> {

    public abstract List<?> getAll();

    public abstract Object get(UUID uuid);

    public abstract void delete(UUID uuid);

}