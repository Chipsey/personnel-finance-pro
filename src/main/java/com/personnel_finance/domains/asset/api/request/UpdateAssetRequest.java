package com.personnel_finance.domains.asset.api.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAssetRequest extends CreateAssetRequest {

    private Boolean active;

}