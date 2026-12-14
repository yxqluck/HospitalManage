package com.projects.manage.controller.Auth.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginVO {

    private String accessToken;

    /**
     * token 有效期，单位秒。
     */
    private Long expiresIn;
}
