package com.auth.domain.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Permission {

    // Admin permissions
    ADMIN_READ("admin:read"),
    ADMIN_WRITE("admin:write"),
    ADMIN_UPDATE("admin:update"),
    ADMIN_DELETE("admin:delete"),

    // Manager permissions
    MANAGER_READ("manager:read"),
    MANAGER_WRITE("manager:write"),
    MANAGER_UPDATE("manager:update"),
    MANAGER_DELETE("manager:delete"),

    // User permissions
    USER_READ("user:read"),
    USER_WRITE("user:write"),
    USER_UPDATE("user:update"),
    USER_DELETE("user:delete");

    private final String permission;
}
