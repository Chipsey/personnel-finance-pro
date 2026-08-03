package com.personnel_finance.platform.scheduler.domain.entity;

import com.personnel_finance.platform.persistence.entity.SoftDeleteEntity;
import com.personnel_finance.platform.scheduler.domain.enums.JobCode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pf_job_definition")
@Getter
@Setter
@NoArgsConstructor
public class Job extends SoftDeleteEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 100)
    private JobCode code;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(name = "procedure_name", nullable = false, length = 200)
    private String procedureName;

    @Column(name = "interval_minutes", nullable = false)
    private Integer intervalMinutes;

    @Column(name = "last_started_at")
    private LocalDateTime lastStartedAt;

    @Column(name = "last_completed_at")
    private LocalDateTime lastCompletedAt;

    @Column(name = "execution_count", nullable = false)
    private Integer executionCount = 0;

    @Column(name = "max_execution_count")
    private Integer maxExecutionCount;

    @Column(nullable = false)
    private Boolean active;

    public boolean shouldRun() {

        if (!Boolean.TRUE.equals(active)) {
            return false;
        }

        if (maxExecutionCount != null &&
                executionCount >= maxExecutionCount) {
            return false;
        }

        if (lastCompletedAt == null) {
            return true;
        }

        return lastCompletedAt
                .plusMinutes(intervalMinutes)
                .isBefore(LocalDateTime.now());

    }

    public void markStarted() {

        lastStartedAt = LocalDateTime.now();

        executionCount++;

    }

    public void markCompleted() {

        lastCompletedAt = LocalDateTime.now();

    }

    public void resetExecutionCountIfNewDay() {

        if (lastCompletedAt == null) {
            return;
        }

        if (!lastCompletedAt.toLocalDate().equals(LocalDate.now())) {
            executionCount = 0;
        }

    }

}