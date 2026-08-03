package com.personnel_finance.platform.scheduler.application.service.impl;

import com.personnel_finance.platform.scheduler.application.service.SchedulerService;
import com.personnel_finance.platform.scheduler.domain.entity.Job;
import com.personnel_finance.platform.scheduler.domain.entity.JobExecution;
import com.personnel_finance.platform.scheduler.domain.enums.JobCode;
import com.personnel_finance.platform.scheduler.domain.enums.JobExecutionStatus;
import com.personnel_finance.platform.scheduler.domain.repository.JobExecutionRepository;
import com.personnel_finance.platform.scheduler.domain.repository.JobRepository;
import com.personnel_finance.platform.scheduler.infrastructure.executor.ProcedureExecutor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class SchedulerServiceImpl implements SchedulerService {

    private final JobRepository jobRepository;
    private final JobExecutionRepository jobExecutionRepository;
    private final ProcedureExecutor procedureExecutor;

    @Override
    public void execute(JobCode jobCode) {

        log.debug("Checking scheduler job [{}].", jobCode);

        Job job = jobRepository.findByCodeAndDeletedFalse(jobCode).orElseGet(() -> {
            log.warn("Scheduler job [{}] not found.", jobCode);
            return null;
        });

        if (job == null) {

            log.warn("Scheduler job [{}] not found.", jobCode);

            return;

        }

        job.resetExecutionCountIfNewDay();

        if (!job.shouldRun()) {

            log.debug("Scheduler job [{}] is not due.", jobCode);

            return;

        }

        log.info("Executing scheduler job [{}].", jobCode);

        job.markStarted();
        jobRepository.save(job);

        JobExecution execution = new JobExecution();

        execution.setJob(job);
        execution.setStartedAt(LocalDateTime.now());
        execution.setStatus(JobExecutionStatus.STARTED);

        jobExecutionRepository.save(execution);

        try {

            String message = procedureExecutor.execute(job.getProcedureName());

            job.markCompleted();

            execution.setCompletedAt(LocalDateTime.now());
            execution.setStatus(JobExecutionStatus.SUCCESS);
            execution.setMessage(message);

            log.info("Scheduler job [{}] completed successfully.", jobCode);

        } catch (Exception ex) {

            job.setLastCompletedAt(LocalDateTime.now());

            execution.setCompletedAt(LocalDateTime.now());
            execution.setStatus(JobExecutionStatus.FAILED);
            execution.setMessage(ex.getMessage() == null ? "Unknown error." : ex.getMessage());

            log.error("Scheduler job [{}] failed.", jobCode, ex);

        }

        jobRepository.save(job);
        jobExecutionRepository.save(execution);

    }

}