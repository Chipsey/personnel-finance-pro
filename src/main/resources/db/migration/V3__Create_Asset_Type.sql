CREATE TABLE pf_asset_type
(
    id                      BIGSERIAL PRIMARY KEY,

    uuid                    UUID NOT NULL UNIQUE,

    asset_category_id        BIGINT NOT NULL,

    code                     VARCHAR(50) NOT NULL UNIQUE,
    name                     VARCHAR(100) NOT NULL,
    description              VARCHAR(500),

    icon                     VARCHAR(100),
    color                    VARCHAR(20),

    supports_snapshot        BOOLEAN NOT NULL DEFAULT TRUE,
    supports_transactions    BOOLEAN NOT NULL DEFAULT FALSE,
    supports_interest        BOOLEAN NOT NULL DEFAULT FALSE,

    sort_order               INTEGER NOT NULL DEFAULT 0,

    active                   BOOLEAN NOT NULL DEFAULT TRUE,
    system_defined           BOOLEAN NOT NULL DEFAULT TRUE,

    version                  BIGINT NOT NULL DEFAULT 0,

    created_at               TIMESTAMP NOT NULL,
    updated_at               TIMESTAMP NOT NULL,

    created_by               VARCHAR(100) NOT NULL,
    updated_by               VARCHAR(100) NOT NULL,

    deleted                  BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at               TIMESTAMP,
    deleted_by               VARCHAR(100),

    CONSTRAINT fk_asset_type_category
        FOREIGN KEY(asset_category_id)
        REFERENCES pf_asset_category(id)
);

CREATE INDEX idx_asset_type_category
ON pf_asset_type(asset_category_id);

CREATE INDEX idx_asset_type_code
ON pf_asset_type(code);

INSERT INTO pf_asset_type
(
uuid,
asset_category_id,
code,
name,
supports_snapshot,
supports_transactions,
supports_interest,
sort_order,
active,
system_defined,
created_at,
updated_at,
created_by,
updated_by
)
SELECT
gen_random_uuid(),
c.id,
'SAVINGS_ACCOUNT',
'Savings Account',
TRUE,
TRUE,
TRUE,
1,
TRUE,
TRUE,
NOW(),
NOW(),
'SYSTEM',
'SYSTEM'
FROM pf_asset_category c
WHERE c.code='BANK';