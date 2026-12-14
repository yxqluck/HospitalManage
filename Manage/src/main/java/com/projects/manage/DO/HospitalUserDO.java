package com.projects.manage.DO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 系统登录账号，对应 hospital_user 表。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HospitalUserDO {

    private Long userId;

    private String username;

    /**
     * BCrypt 哈希，不是明文密码。
     */
    private String password;

    private String nickname;

    /**
     * ADMIN / DOCTOR / NURSE
     */
    private String role;

    /**
     * 关联医生 ID，仅医生账号使用，可以为空。
     */
    private Long doctorId;

    /**
     * 0 正常，1 禁用。
     */
    private Integer status;

    /**
     * 0 正常，1 已删除。
     */
    private Integer deleted;

    private LocalDateTime createTime;
}
