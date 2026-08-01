package com.personnel_finance.platform.context;

/**
 * Stores the current RequestContext for the lifetime of a request.
 *
 * <p>
 * This class is the single access point for request scoped information.
 * No other class in the platform should use ThreadLocal directly.
 * </p>
 */
public final class RequestContextHolder {

    private static final ThreadLocal<RequestContext> CONTEXT =
            new ThreadLocal<>();

    private RequestContextHolder() {
    }

    /**
     * Stores the current request context.
     *
     * @param context Request context
     */
    public static void set(RequestContext context) {
        CONTEXT.set(context);
    }

    /**
     * Returns the current request context.
     *
     * @return current request context or null
     */
    public static RequestContext get() {
        return CONTEXT.get();
    }

    /**
     * Clears the current request context.
     * Must be called after every request.
     */
    public static void clear() {
        CONTEXT.remove();
    }

}