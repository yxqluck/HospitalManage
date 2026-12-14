package com.projects.manage.service.Auth;

import com.projects.manage.DTO.LoginReq;
import com.projects.manage.controller.Auth.VO.LoginVO;
import com.projects.manage.controller.Auth.VO.UserInfoVO;

public interface AuthService {

    /**
     * 登录成功返回 token，失败返回 null。
     */
    LoginVO login(LoginReq req);

    /**
     * 获取当前登录用户、角色、权限。
     */
    UserInfoVO getInfo();

    void logout();
}
