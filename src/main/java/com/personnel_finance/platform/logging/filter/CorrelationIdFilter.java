package com.personnel_finance.platform.logging.filter;

import com.personnel_finance.platform.constants.HttpHeaders;
import com.personnel_finance.platform.context.RequestContext;
import com.personnel_finance.platform.context.RequestContextHolder;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

/**
 * Creates and manages the request correlation context.
 *
 * Every request entering the application passes through this filter.
 */
@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        UUID correlationId = resolveCorrelationId(request);

        RequestContext context = RequestContext.builder()
                .correlationId(correlationId)
                .requestUri(request.getRequestURI())
                .httpMethod(request.getMethod())
                .clientIp(resolveClientIp(request))
                .locale(request.getLocale().toLanguageTag())
                .requestTime(Instant.now())
                .build();

        RequestContextHolder.set(context);

        response.setHeader(HttpHeaders.CORRELATION_ID, correlationId.toString());

        try {

            filterChain.doFilter(request, response);

        } finally {

            RequestContextHolder.clear();

        }

    }

    /**
     * Resolves the correlation ID from the request.
     * Generates one if absent.
     */
    private UUID resolveCorrelationId(HttpServletRequest request) {

        String value = request.getHeader(HttpHeaders.CORRELATION_ID);

        if (value == null || value.isBlank()) {
            return UUID.randomUUID();
        }

        try {

            return UUID.fromString(value);

        } catch (IllegalArgumentException ex) {

            return UUID.randomUUID();

        }

    }

    /**
     * Resolves the client IP.
     */
    private String resolveClientIp(HttpServletRequest request) {

        String forwarded = request.getHeader("X-Forwarded-For");

        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }

        return request.getRemoteAddr();

    }

}