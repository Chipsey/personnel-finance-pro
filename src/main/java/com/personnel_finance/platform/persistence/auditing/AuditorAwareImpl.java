package com.personnel_finance.platform.persistence.auditing;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Provides the current auditor for JPA auditing.
 *
 * Initially returns SYSTEM.
 *
 * Later this will integrate with Spring Security and RequestContext.
 */
@Component
public class AuditorAwareImpl implements AuditorAware<String> {

    private static final String SYSTEM = "SYSTEM";

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(SYSTEM);
    }

}