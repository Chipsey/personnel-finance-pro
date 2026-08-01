package com.personnel_finance.domains.asset.api.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AssetResponse {

    private UUID uuid;

    private String name;

    private String currencyCode;

    private String institution;

    private String accountNumber;

    private String assetType;

    private String assetCategory;

    private Boolean active;

}