package com.support.hub.config;

public class SecurityConstants {
    public static final String ADMIN = "ADMIN";
    public static final String AGENT = "AGENT";
    public static final String CUSTOMER = "CUSTOMER";

    public static final String HAS_ROLE_CUSTOMER = "hasRole('" + CUSTOMER + "')";
    public static final String HAS_ROLE_ADMIN = "hasRole('" + ADMIN + "')";
    public static final String HAS_ROLE_AGENT = "hasRole('" + AGENT + "')";
    public static final String HAS_ANY_STAFF = "hasAnyRole('" + ADMIN + "', '" + AGENT + "')";
}