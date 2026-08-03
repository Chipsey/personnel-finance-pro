CREATE TABLE pf_asset_snapshot
(
    id                  BIGSERIAL PRIMARY KEY,

    uuid                UUID NOT NULL UNIQUE,

    asset_id            BIGINT NOT NULL,

    snapshot_date       DATE NOT NULL,

    balance             NUMERIC(19,4) NOT NULL,

    notes               VARCHAR(500),

    version             BIGINT NOT NULL DEFAULT 0,

    created_at          TIMESTAMP NOT NULL,
    updated_at          TIMESTAMP NOT NULL,

    created_by          VARCHAR(100) NOT NULL,
    updated_by          VARCHAR(100) NOT NULL,

    CONSTRAINT fk_pf_asset_snapshot_asset
        FOREIGN KEY (asset_id)
        REFERENCES pf_asset(id),

    CONSTRAINT uq_pf_asset_snapshot_asset_date
        UNIQUE (asset_id, snapshot_date)
);

CREATE INDEX idx_pf_asset_snapshot_asset
ON pf_asset_snapshot(asset_id);

CREATE INDEX idx_pf_asset_snapshot_date
ON pf_asset_snapshot(snapshot_date);