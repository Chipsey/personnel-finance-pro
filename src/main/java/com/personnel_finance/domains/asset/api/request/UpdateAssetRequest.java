package com.personnel_finance.domains.asset.api.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAssetRequest {

    @NotBlank
    private String name;

    private String institution;

    private String accountNumber;

    private String notes;

    private Boolean active;

}