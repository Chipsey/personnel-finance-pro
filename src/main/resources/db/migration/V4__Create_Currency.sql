CREATE TABLE pf_currency
(
    id                  BIGSERIAL PRIMARY KEY,

    uuid                UUID NOT NULL UNIQUE,

    code                VARCHAR(3) NOT NULL UNIQUE,

    name                VARCHAR(100) NOT NULL,

    symbol              VARCHAR(10),

    decimal_places      INTEGER NOT NULL DEFAULT 2,

    active              BOOLEAN NOT NULL DEFAULT TRUE,

    system_defined      BOOLEAN NOT NULL DEFAULT TRUE,

    version             BIGINT NOT NULL DEFAULT 0,

    created_at          TIMESTAMP NOT NULL,
    updated_at          TIMESTAMP NOT NULL,

    created_by          VARCHAR(100) NOT NULL,
    updated_by          VARCHAR(100) NOT NULL,

    deleted             BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at          TIMESTAMP,
    sort_order       INTEGER      NOT NULL DEFAULT 0,
    deleted_by          VARCHAR(100)
);

CREATE INDEX idx_pf_currency_code
ON pf_currency(code);

INSERT INTO pf_currency
(
    uuid,
    code,
    name,
    symbol,
    decimal_places,
    active,
    system_defined,
    created_at,
    updated_at,
    created_by,
    updated_by
)
VALUES
(gen_random_uuid(),'LKR','Sri Lankan Rupee','Rs',2,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),
(gen_random_uuid(),'USD','US Dollar','$',2,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),
(gen_random_uuid(),'EUR','Euro','€',2,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),
(gen_random_uuid(),'GBP','British Pound','£',2,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM'),
(gen_random_uuid(),'JPY','Japanese Yen','¥',0,TRUE,TRUE,NOW(),NOW(),'SYSTEM','SYSTEM');