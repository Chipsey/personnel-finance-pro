CREATE TABLE pf_asset
(
    id                  BIGSERIAL PRIMARY KEY,

    uuid                UUID NOT NULL UNIQUE,

    asset_type_id       BIGINT NOT NULL,

    currency_id         BIGINT NOT NULL,

    name                VARCHAR(150) NOT NULL,

    institution         VARCHAR(150),

    account_number      VARCHAR(100),
    sort_order       INTEGER      NOT NULL DEFAULT 0,

    notes               TEXT,

    active              BOOLEAN NOT NULL DEFAULT TRUE,

    version             BIGINT NOT NULL DEFAULT 0,

    created_at          TIMESTAMP NOT NULL,
    updated_at          TIMESTAMP NOT NULL,

    created_by          VARCHAR(100) NOT NULL,
    updated_by          VARCHAR(100) NOT NULL,

    deleted             BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at          TIMESTAMP,
    deleted_by          VARCHAR(100),

    CONSTRAINT fk_pf_asset_asset_type
        FOREIGN KEY (asset_type_id)
        REFERENCES pf_asset_type(id),

    CONSTRAINT fk_pf_asset_currency
        FOREIGN KEY (currency_id)
        REFERENCES pf_currency(id)
);

CREATE INDEX idx_pf_asset_uuid
ON pf_asset(uuid);

CREATE INDEX idx_pf_asset_asset_type
ON pf_asset(asset_type_id);

CREATE INDEX idx_pf_asset_currency
ON pf_asset(currency_id);

CREATE INDEX idx_pf_asset_active
ON pf_asset(active);

INSERT INTO pf_asset
(
    uuid,
    asset_type_id,
    currency_id,
    name,
    institution,
    account_number,
    sort_order,
    notes,
    active,
    created_at,
    updated_at,
    created_by,
    updated_by
)
VALUES
(
    gen_random_uuid(),
    1,                              -- Existing Asset Type ID
    1,                              -- LKR Currency ID
    'Commercial Bank Savings',
    'Commercial Bank',
    '1234567890',
    0,
    'Test asset',
    TRUE,
    NOW(),
    NOW(),
    'SYSTEM',
    'SYSTEM'
);