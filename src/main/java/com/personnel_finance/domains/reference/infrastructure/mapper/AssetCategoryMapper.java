package com.personnel_finance.domains.reference.infrastructure.mapper;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.domain.entity.AssetCategory;
import com.personnel_finance.platform.config.CentralMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = CentralMapperConfig.class)
public interface AssetCategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "uuid", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deletedBy", ignore = true)
    @Mapping(target = "systemDefined", ignore = true)
    AssetCategory toEntity(CreateAssetCategoryRequest request);

    AssetCategoryResponse toResponse(AssetCategory entity);

}