CREATE TABLE pf_job_execution
(
    id              BIGSERIAL PRIMARY KEY,

    uuid            UUID NOT NULL UNIQUE,

    job_id          BIGINT NOT NULL,

    started_at      TIMESTAMP NOT NULL,

    completed_at    TIMESTAMP,

    status          VARCHAR(30) NOT NULL,

    message         VARCHAR(1000),

    version         BIGINT NOT NULL DEFAULT 0,

    created_at      TIMESTAMP NOT NULL,
    updated_at      TIMESTAMP NOT NULL,

    created_by      VARCHAR(100) NOT NULL,
    updated_by      VARCHAR(100) NOT NULL,

    CONSTRAINT fk_pf_job_execution_job
        FOREIGN KEY (job_id)
        REFERENCES pf_job_definition(id)
);

CREATE INDEX idx_pf_job_execution_job
ON pf_job_execution(job_id);

CREATE INDEX idx_pf_job_execution_started_at
ON pf_job_execution(started_at);

CREATE INDEX idx_pf_job_execution_status
ON pf_job_execution(status);