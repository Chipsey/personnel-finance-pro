package com.personnel_finance.platform.scheduler.application.timer;

import com.personnel_finance.platform.scheduler.application.service.SchedulerService;
import com.personnel_finance.platform.scheduler.domain.enums.JobCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SchedulerTimer {

    private final SchedulerService schedulerService;

    @Scheduled(fixedDelay = 30000)
    public void run() {

        log.debug("Scheduler timer triggered.");

        schedulerService.execute(JobCode.ASSET_SNAPSHOT);

    }

}