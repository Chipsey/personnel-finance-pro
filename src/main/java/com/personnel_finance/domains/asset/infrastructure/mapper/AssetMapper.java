package com.personnel_finance.domains.asset.infrastructure.mapper;

import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.platform.config.CentralMapperConfig;
import org.mapstruct.*;

@Mapper(config = CentralMapperConfig.class)
public interface AssetMapper {

    @Mapping(target = "assetType", ignore = true)
    @Mapping(target = "currency", ignore = true)
    @Mapping(target = "active", constant = "true")
    Asset toEntity(CreateAssetRequest request);

    @Mapping(target = "assetTypeUuid", source = "assetType.uuid")
    @Mapping(target = "assetType", source = "assetType.name")
    @Mapping(target = "currencyUuid", source = "currency.uuid")
    @Mapping(target = "currency", source = "currency.code")
    AssetResponse toResponse(Asset entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void update(UpdateAssetRequest request, @MappingTarget Asset entity);
}