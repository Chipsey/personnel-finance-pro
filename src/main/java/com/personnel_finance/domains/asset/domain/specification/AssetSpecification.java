package com.personnel_finance.domains.asset.domain.specification;

import com.personnel_finance.domains.asset.api.request.AssetSearchRequest;
import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.platform.specification.SpecificationBuilder;
import org.springframework.data.jpa.domain.Specification;

public final class AssetSpecification {

    private AssetSpecification() {
    }

    public static Specification<Asset> build(AssetSearchRequest request) {

        return SpecificationBuilder.<Asset>builder()
                .notDeleted()
                .equal("active", request.getActive())
                .like("name", request.getKeyword())
                .like("institution", request.getKeyword())
                .like("accountNumber", request.getKeyword())
                .equal("assetType.uuid", request.getAssetTypeUuid())
                .equal("currency.uuid", request.getCurrencyUuid())
                .build();
    }

}