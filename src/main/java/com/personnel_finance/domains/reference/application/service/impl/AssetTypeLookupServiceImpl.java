package com.personnel_finance.domains.reference.application.service.impl;

import com.personnel_finance.domains.reference.application.service.AssetTypeLookupService;
import com.personnel_finance.domains.reference.domain.entity.AssetType;
import com.personnel_finance.domains.reference.domain.repository.AssetTypeRepository;
import com.personnel_finance.platform.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssetTypeLookupServiceImpl implements AssetTypeLookupService {

    private final AssetTypeRepository repository;

    @Override
    public AssetType get(UUID uuid) {

        return repository.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("Asset Type", uuid.toString()));
    }

}