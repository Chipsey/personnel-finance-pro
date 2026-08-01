CREATE TABLE pf_asset_category
(
    id               BIGSERIAL PRIMARY KEY,
    uuid             UUID         NOT NULL UNIQUE,

    code             VARCHAR(50)  NOT NULL UNIQUE,
    name             VARCHAR(100) NOT NULL,
    description      VARCHAR(500),

    icon             VARCHAR(100),
    color            VARCHAR(20),

    sort_order       INTEGER      NOT NULL DEFAULT 0,

    active           BOOLEAN      NOT NULL DEFAULT TRUE,
    system_defined   BOOLEAN      NOT NULL DEFAULT TRUE,

    version          BIGINT       NOT NULL DEFAULT 0,

    created_at       TIMESTAMP    NOT NULL,
    updated_at       TIMESTAMP    NOT NULL,

    created_by       VARCHAR(100) NOT NULL,
    updated_by       VARCHAR(100) NOT NULL,

    deleted          BOOLEAN      NOT NULL DEFAULT FALSE,
    deleted_at       TIMESTAMP,
    deleted_by       VARCHAR(100)
);

CREATE INDEX idx_pf_asset_category_code
ON pf_asset_category(code);

CREATE INDEX idx_pf_asset_category_active
ON pf_asset_category(active);

CREATE INDEX idx_pf_asset_category_sort
ON pf_asset_category(sort_order);

INSERT INTO pf_asset_category
(
    uuid,
    code,
    name,
    description,
    icon,
    color,
    sort_order,
    active,
    system_defined,
    created_at,
    updated_at,
    created_by,
    updated_by
)
VALUES
(gen_random_uuid(),'CASH','Cash','Physical cash','wallet','#4CAF50',1,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'BANK','Bank','Bank accounts','account_balance','#1976D2',2,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'INVESTMENT','Investment','Investment products','trending_up','#673AB7',3,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'PROPERTY','Property','Real estate','home','#795548',4,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'VEHICLE','Vehicle','Vehicles','directions_car','#607D8B',5,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'PRECIOUS_METAL','Precious Metal','Gold and silver','diamond','#FFC107',6,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'CRYPTO','Crypto','Cryptocurrency','currency_bitcoin','#FF9800',7,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),

(gen_random_uuid(),'OTHER','Other','Other assets','category','#9E9E9E',99,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM');