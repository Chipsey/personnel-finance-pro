package com.personnel_finance.platform.scheduler.domain.repository;

import com.personnel_finance.platform.persistence.repository.BaseRepository;
import com.personnel_finance.platform.scheduler.domain.entity.Job;
import com.personnel_finance.platform.scheduler.domain.enums.JobCode;

import java.util.Optional;

public interface JobRepository extends BaseRepository<Job> {

    Optional<Job> findByCodeAndDeletedFalse(JobCode code);

}