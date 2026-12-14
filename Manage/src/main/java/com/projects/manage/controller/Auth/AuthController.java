package com.projects.manage.controller.Auth;

import com.projects.manage.DTO.LoginReq;
import com.projects.manage.common.Result;
import com.projects.manage.controller.Auth.VO.LoginVO;
import com.projects.manage.controller.Auth.VO.UserInfoVO;
import com.projects.manage.service.Auth.AuthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hospital/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginReq req) {
        LoginVO loginVO = authService.login(req);
        if (loginVO == null) {
            return Result.error(1, "用户名或密码错误");
        }
        return Result.success(loginVO);
    }

    @GetMapping("/get-info")
    public Result<UserInfoVO> getInfo() {
        UserInfoVO userInfo = authService.getInfo();
        if (userInfo == null) {
            return Result.error(401, "登录已过期");
        }
        return Result.success(userInfo);
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        authService.logout();
        return Result.success();
    }
}
