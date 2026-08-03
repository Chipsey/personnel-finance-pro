package com.personnel_finance.domains.asset.application.usecase;

import com.personnel_finance.domains.asset.application.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteAssetUseCase {

    private final AssetService assetService;

    public void execute(UUID uuid) {
        assetService.delete(uuid);
    }

}