package com.personnel_finance.domains.asset.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateAssetRequest {

    @NotNull
    private UUID assetTypeUuid;

    @NotNull
    private UUID currencyUuid;

    @NotBlank
    private String name;

    private String institution;

    private String accountNumber;

    private String notes;

}