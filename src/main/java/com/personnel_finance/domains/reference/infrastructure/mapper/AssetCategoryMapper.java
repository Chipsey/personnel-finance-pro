package com.personnel_finance.domains.reference.infrastructure.mapper;

import com.personnel_finance.domains.reference.api.request.CreateAssetCategoryRequest;
import com.personnel_finance.domains.reference.api.response.AssetCategoryResponse;
import com.personnel_finance.domains.reference.domain.entity.AssetCategory;
import com.personnel_finance.platform.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AssetCategoryMapper extends BaseMapper<
        AssetCategory,
        CreateAssetCategoryRequest,
        AssetCategoryResponse> {

}