package com.projects.manage.controller.Auth.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserVO {

    private Long id;

    private String username;

    private String nickname;

    private String avatar;

    private Long deptId;

    /**
     * ADMIN / DOCTOR / NURSE
     */
    private String role;
}
