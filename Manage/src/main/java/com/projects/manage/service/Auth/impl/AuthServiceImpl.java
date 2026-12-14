package com.projects.manage.service.Auth.impl;

import com.projects.manage.DO.HospitalUserDO;
import com.projects.manage.DTO.LoginReq;
import com.projects.manage.auth.JwtUtils;
import com.projects.manage.auth.LoginUser;
import com.projects.manage.auth.RolePermissions;
import com.projects.manage.auth.UserContext;
import com.projects.manage.controller.Auth.VO.LoginVO;
import com.projects.manage.controller.Auth.VO.UserInfoVO;
import com.projects.manage.controller.Auth.VO.UserVO;
import com.projects.manage.mapper.HospitalUserMapper;
import com.projects.manage.service.Auth.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {

    private final HospitalUserMapper hospitalUserMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtils jwtUtils;

    public AuthServiceImpl(HospitalUserMapper hospitalUserMapper,
                           PasswordEncoder passwordEncoder,
                           JwtUtils jwtUtils) {
        this.hospitalUserMapper = hospitalUserMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public LoginVO login(LoginReq req) {
        if (req == null || req.getUsername() == null || req.getPassword() == null) {
            return null;
        }
        String username = req.getUsername().trim();
        if (username.isEmpty() || req.getPassword().isEmpty()) {
            return null;
        }

        HospitalUserDO user = hospitalUserMapper.findByUsername(username);
        if (user == null || user.getStatus() == null || user.getStatus() == 1) {
            return null;
        }
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return null;
        }

        LoginUser loginUser = toLoginUser(user);
        String token = jwtUtils.createToken(loginUser);
        return new LoginVO(token, jwtUtils.getExpireSeconds());
    }

    @Override
    public UserInfoVO getInfo() {
        LoginUser loginUser = UserContext.get();
        if (loginUser == null) {
            return null;
        }

        UserVO user = new UserVO(
                loginUser.getUserId(),
                loginUser.getUsername(),
                loginUser.getNickname(),
                "",
                0L,
                loginUser.getRole()
        );
        Set<String> permissions = loginUser.getPermissions();
        List<String> permissionList = permissions == null ? new ArrayList<>() : new ArrayList<>(permissions);
        return new UserInfoVO(user, List.of(loginUser.getRole()), permissionList);
    }

    @Override
    public void logout() {
        UserContext.clear();
    }

    private LoginUser toLoginUser(HospitalUserDO user) {
        return new LoginUser(
                user.getUserId(),
                user.getUsername(),
                user.getNickname(),
                user.getRole(),
                user.getDoctorId(),
                RolePermissions.of(user.getRole())
        );
    }
}
