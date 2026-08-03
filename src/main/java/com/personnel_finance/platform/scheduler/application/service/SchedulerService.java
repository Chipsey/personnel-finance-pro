package com.personnel_finance.platform.scheduler.application.service;

import com.personnel_finance.platform.scheduler.domain.enums.JobCode;

public interface SchedulerService {

    void execute(JobCode jobCode);

}