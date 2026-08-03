package com.personnel_finance.domains.asset.application.usecase;

import com.personnel_finance.domains.asset.api.response.AssetResponse;
import com.personnel_finance.domains.asset.application.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetAssetUseCase {

    private final AssetService assetService;

    public AssetResponse execute(UUID uuid) {
        return assetService.get(uuid);
    }

}