package com.projects.manage.auth;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/**
 * 角色到权限的映射。
 *
 * 单角色模型：一个账号只有一个角色，权限由角色推导，不单独建权限表。
 */
public final class RolePermissions {

    public static final String ALL_PERMISSION = "*:*:*";

    private static final Set<String> DOCTOR_PERMISSIONS = Set.of(
            "hospital:room:view",
            "hospital:bed:view",
            "hospital:patient:view",
            "hospital:doctor:view",
            "hospital:inpatient:view",
            "hospital:treat:view",
            "hospital:treat:edit",
            "hospital:statistics:view"
    );

    private static final Set<String> NURSE_PERMISSIONS = Set.of(
            "hospital:room:view",
            "hospital:bed:view",
            "hospital:patient:view",
            "hospital:patient:edit",
            "hospital:doctor:view",
            "hospital:inpatient:view",
            "hospital:inpatient:admit",
            "hospital:inpatient:discharge",
            "hospital:inpatient:change-bed",
            "hospital:treat:view",
            "hospital:statistics:view"
    );

    private static final Map<String, Set<String>> ROLE_PERMISSIONS = Map.of(
            "ADMIN", Set.of(ALL_PERMISSION),
            "DOCTOR", DOCTOR_PERMISSIONS,
            "NURSE", NURSE_PERMISSIONS
    );

    private RolePermissions() {
    }

    public static Set<String> of(String role) {
        if (role == null) {
            return Set.of();
        }
        return ROLE_PERMISSIONS.getOrDefault(role, Set.of());
    }

    public static boolean hasAny(LoginUser user, String[] required) {
        if (user == null || required == null || required.length == 0) {
            return true;
        }
        Set<String> permissions = user.getPermissions();
        if (permissions == null || permissions.isEmpty()) {
            return false;
        }
        if (permissions.contains(ALL_PERMISSION)) {
            return true;
        }
        return Arrays.stream(required).anyMatch(permissions::contains);
    }
}
