CREATE TABLE pf_job_definition
(
    id                      BIGSERIAL PRIMARY KEY,

    uuid                    UUID NOT NULL UNIQUE,

    code                    VARCHAR(100) NOT NULL UNIQUE,

    name                    VARCHAR(200) NOT NULL,

    procedure_name          VARCHAR(200) NOT NULL,

    interval_minutes        INTEGER NOT NULL,

    last_started_at         TIMESTAMP,

    last_completed_at       TIMESTAMP,

    execution_count         INTEGER NOT NULL DEFAULT 0,

    max_execution_count     INTEGER NOT NULL DEFAULT 100,

    active                  BOOLEAN NOT NULL DEFAULT TRUE,

    version                 BIGINT NOT NULL DEFAULT 0,

    created_at              TIMESTAMP NOT NULL,
    updated_at              TIMESTAMP NOT NULL,

    created_by              VARCHAR(100) NOT NULL,
    updated_by              VARCHAR(100) NOT NULL,

    deleted                 BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at              TIMESTAMP,
    deleted_by              VARCHAR(100)
);

INSERT INTO pf_job_definition
(
    uuid,
    code,
    name,
    procedure_name,
    interval_minutes,
    active,
    created_at,
    updated_at,
    created_by,
    updated_by,
    max_execution_count
)
VALUES
(
    gen_random_uuid(),
    'ASSET_SNAPSHOT',
    'Asset Snapshot Generator',
    'sp_generate_asset_snapshots',
    1,
    TRUE,
    NOW(),
    NOW(),
    'SYSTEM',
    'SYSTEM',
    10
);