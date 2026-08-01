package com.personnel_finance.domains.reference.application.service.impl;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.request.UpdateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.application.service.AssetCategoryService;
import com.personnel_finance.domains.reference.domain.entity.AssetCategory;
import com.personnel_finance.domains.reference.domain.repository.AssetCategoryRepository;
import com.personnel_finance.domains.reference.infrastructure.mapper.AssetCategoryMapper;
import com.personnel_finance.platform.exception.ExceptionFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssetCategoryServiceImpl implements AssetCategoryService {

    private final AssetCategoryRepository repository;
    private final AssetCategoryMapper mapper;

    @Override
    public AssetCategoryResponse create(CreateAssetCategoryRequest request) {

        if (repository.existsByCode(request.getCode())) {
            throw ExceptionFactory.assetCategoryAlreadyExists(request.getCode());
        }

        AssetCategory entity = mapper.toEntity(request);

        entity = repository.save(entity);

        log.info("Asset Category created : {}", entity.getCode());

        return mapper.toResponse(entity);
    }

    @Override
    public AssetCategoryResponse update(UUID uuid,
                                        UpdateAssetCategoryRequest request) {

        AssetCategory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> ExceptionFactory.assetCategoryNotFound(uuid));

        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setIcon(request.getIcon());
        entity.setColor(request.getColor());
        entity.setSortOrder(request.getSortOrder());
        entity.setActive(request.getActive());

        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public AssetCategoryResponse get(UUID uuid) {

        return mapper.toResponse(
                repository.findByUuid(uuid).orElseThrow()
        );

    }

    @Override
    public List<AssetCategoryResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public void delete(UUID uuid) {

        AssetCategory entity = repository.findByUuid(uuid)
                .orElseThrow();

        entity.setDeleted(true);

        repository.save(entity);

    }

}