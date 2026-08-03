package com.personnel_finance.domains.asset.application.service.impl;

import com.personnel_finance.domains.asset.api.request.AssetSearchRequest;
import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.service.AssetService;
import com.personnel_finance.domains.asset.application.validator.AssetValidator;
import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.domains.asset.domain.repository.AssetRepository;
import com.personnel_finance.domains.asset.domain.specification.AssetSpecification;
import com.personnel_finance.domains.asset.infrastructure.mapper.AssetMapper;
import com.personnel_finance.domains.reference.application.service.AssetTypeLookupService;
import com.personnel_finance.domains.reference.application.service.CurrencyLookupService;
import com.personnel_finance.platform.exception.ResourceNotFoundException;
import com.personnel_finance.platform.pagination.PageableFactory;
import com.personnel_finance.platform.pagination.mapper.PageMapper;
import com.personnel_finance.platform.pagination.response.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AssetServiceImpl implements AssetService {

    private final AssetRepository repository;
    private final AssetMapper mapper;
    private final AssetValidator validator;
    private final AssetTypeLookupService assetTypeLookupService;
    private final CurrencyLookupService currencyLookupService;
    private final PageMapper pageMapper;

    @Override
    public AssetResponse create(CreateAssetRequest request) {

        validator.validate(request);

        Asset asset = mapper.toEntity(request);

        asset.setAssetType(assetTypeLookupService.get(request.getAssetTypeUuid()));
        asset.setCurrency(currencyLookupService.get(request.getCurrencyUuid()));

        asset = repository.save(asset);

        return mapper.toResponse(asset);

    }

    @Override
    public AssetResponse update(UUID uuid, UpdateAssetRequest request) {

        Asset asset = getEntity(uuid);

        validator.validate(request, asset);

        mapper.update(request, asset);

        asset.setAssetType(assetTypeLookupService.get(request.getAssetTypeUuid()));
        asset.setCurrency(currencyLookupService.get(request.getCurrencyUuid()));

        asset = repository.save(asset);

        return mapper.toResponse(asset);

    }

    @Override
    public void delete(UUID uuid) {

        Asset asset = getEntity(uuid);

        asset.setDeleted(true);

        repository.save(asset);

    }

    @Override
    @Transactional(readOnly = true)
    public AssetResponse get(UUID uuid) {

        return mapper.toResponse(getEntity(uuid));

    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<AssetResponse> search(AssetSearchRequest request) {

        Pageable pageable = PageableFactory.from(request);

        Page<Asset> page = repository.findAll(AssetSpecification.build(request), pageable);

        return pageMapper.map(page.map(mapper::toResponse));

    }

    @Override
    @Transactional(readOnly = true)
    public Asset getEntity(UUID uuid) {

        return repository.findByUuidAndDeletedFalse(uuid).orElseThrow(() -> new ResourceNotFoundException("Asset", uuid.toString()));

    }

}