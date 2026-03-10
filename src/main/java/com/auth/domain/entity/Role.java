package com.auth.domain.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum Role {

    USER(Set.of(
            Permission.USER_READ,
            Permission.USER_WRITE,
            Permission.USER_UPDATE,
            Permission.USER_DELETE
    )),

    MANAGER(Set.of(
            Permission.MANAGER_READ,
            Permission.MANAGER_WRITE,
            Permission.MANAGER_UPDATE,
            Permission.MANAGER_DELETE,
            Permission.USER_READ,
            Permission.USER_WRITE,
            Permission.USER_UPDATE,
            Permission.USER_DELETE
    )),

    ADMIN(Set.of(
            Permission.ADMIN_READ,
            Permission.ADMIN_WRITE,
            Permission.ADMIN_UPDATE,
            Permission.ADMIN_DELETE,
            Permission.MANAGER_READ,
            Permission.MANAGER_WRITE,
            Permission.MANAGER_UPDATE,
            Permission.MANAGER_DELETE,
            Permission.USER_READ,
            Permission.USER_WRITE,
            Permission.USER_UPDATE,
            Permission.USER_DELETE
    ));

    private final Set<Permission> permissions;

    public List<SimpleGrantedAuthority> getAuthorities() {
        var permissionAuthorities = permissions.stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toList());

        permissionAuthorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return Collections.unmodifiableList(permissionAuthorities);
    }
}
