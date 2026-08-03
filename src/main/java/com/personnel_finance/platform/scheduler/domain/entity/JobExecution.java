package com.personnel_finance.platform.scheduler.domain.entity;

import com.personnel_finance.platform.persistence.entity.AuditableEntity;
import com.personnel_finance.platform.scheduler.domain.enums.JobExecutionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "pf_job_execution")
@Getter
@Setter
@NoArgsConstructor
public class JobExecution extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @Column(name = "started_at", nullable = false)
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private JobExecutionStatus status;

    @Column(length = 1000)
    private String message;

}