package com.personnel_finance.platform.context;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;
import java.util.UUID;

/**
 * Represents the execution context of a single request.
 *
 * <p>
 * This context is created once at the beginning of a request and is available
 * throughout the lifecycle of that request.
 * </p>
 *
 * <p>
 * It contains tracing, security and execution metadata that can be consumed
 * by logging, auditing, event publishing and business services.
 * </p>
 */
@Getter
@Builder
@ToString
public final class RequestContext {

    /**
     * Unique identifier used to trace an entire request.
     */
    private final UUID correlationId;

    /**
     * Current authenticated user.
     * Null for anonymous requests.
     */
    private final Long userId;

    /**
     * Future multi-tenant support.
     */
    private final Long tenantId;

    /**
     * Current request language.
     */
    private final String locale;

    /**
     * Client timezone.
     */
    private final String timezone;

    /**
     * HTTP request URI.
     */
    private final String requestUri;

    /**
     * HTTP method.
     */
    private final String httpMethod;

    /**
     * Client IP address.
     */
    private final String clientIp;

    /**
     * Request start timestamp.
     */
    private final Instant requestTime;
}