package com.projects.manage.controller.Auth.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoVO {

    private UserVO user;

    private List<String> roles;

    private List<String> permissions;
}
