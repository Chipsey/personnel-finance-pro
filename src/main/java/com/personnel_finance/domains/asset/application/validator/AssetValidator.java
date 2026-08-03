package com.personnel_finance.domains.asset.application.validator;

import com.personnel_finance.domains.asset.api.request.CreateAssetRequest;
import com.personnel_finance.domains.asset.api.request.UpdateAssetRequest;
import com.personnel_finance.domains.asset.domain.entity.Asset;
import com.personnel_finance.domains.asset.domain.repository.AssetRepository;
import com.personnel_finance.domains.reference.application.service.AssetTypeLookupService;
import com.personnel_finance.domains.reference.application.service.CurrencyLookupService;
import com.personnel_finance.platform.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetValidator {

    private final AssetRepository assetRepository;
    private final AssetTypeLookupService assetTypeLookupService;
    private final CurrencyLookupService currencyLookupService;

    public void validate(CreateAssetRequest request) {

        validateReferences(request.getAssetTypeUuid(), request.getCurrencyUuid());
        validateDuplicate(request.getName(), null);
    }

    public void validate(UpdateAssetRequest request, Asset asset) {

        validateReferences(request.getAssetTypeUuid(), request.getCurrencyUuid());
        validateDuplicate(request.getName(), asset.getId());
    }

    private void validateReferences(java.util.UUID assetTypeUuid, java.util.UUID currencyUuid) {

        assetTypeLookupService.get(assetTypeUuid);
        currencyLookupService.get(currencyUuid);
    }

    private void validateDuplicate(String name, Long currentId) {

        assetRepository.findByNameIgnoreCaseAndDeletedFalse(name).ifPresent(existing -> {

            if (!existing.getId().equals(currentId)) {
                throw new DuplicateResourceException("Asset", name);
            }
        });
    }

}