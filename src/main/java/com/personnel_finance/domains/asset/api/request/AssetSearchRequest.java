package com.personnel_finance.domains.asset.api.request;

import com.personnel_finance.platform.pagination.request.PagedRequest;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AssetSearchRequest extends PagedRequest {

    private UUID assetTypeUuid;

    private UUID currencyUuid;

    private Boolean active;

    private String keyword;

}