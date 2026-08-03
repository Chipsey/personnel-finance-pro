package com.personnel_finance.platform.scheduler.infrastructure.executor;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProcedureExecutorImpl implements ProcedureExecutor {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public String execute(String procedureName) {

        try {

            log.info("Executing procedure [{}].", procedureName);

            jdbcTemplate.execute(buildCallStatement(procedureName));

            log.info("Procedure [{}] completed.", procedureName);

            return "Procedure executed successfully.";

        } catch (Exception ex) {

            log.error("Procedure [{}] failed.", procedureName, ex);

            throw ex;

        }

    }

    private String buildCallStatement(String procedureName) {

        if (!procedureName.matches("^[a-zA-Z0-9_]+$")) {
            throw new IllegalArgumentException("Invalid procedure name.");
        }

        return "CALL " + procedureName + "()";

    }

}