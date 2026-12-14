package com.projects.manage.auth;

import com.projects.manage.DO.HospitalUserDO;
import com.projects.manage.mapper.HospitalUserMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录校验 + 权限校验。
 *
 * 失败时返回 HTTP 200 + body code=401/403，前端 axios 是按 body.code 处理的。
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtils jwtUtils;

    private final HospitalUserMapper hospitalUserMapper;

    public AuthInterceptor(JwtUtils jwtUtils, HospitalUserMapper hospitalUserMapper) {
        this.jwtUtils = jwtUtils;
        this.hospitalUserMapper = hospitalUserMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // CORS 预检请求不校验
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String authorization = request.getHeader("Authorization");
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            writeError(response, 401, "未登录或登录已过期");
            return false;
        }

        String token = authorization.substring("Bearer ".length()).trim();
        Long userId = jwtUtils.parseUserId(token);
        if (userId == null) {
            writeError(response, 401, "未登录或登录已过期");
            return false;
        }

        HospitalUserDO user = hospitalUserMapper.findById(userId);
        if (user == null || user.getStatus() == null || user.getStatus() == 1) {
            writeError(response, 401, "账号不存在或已被禁用");
            return false;
        }

        LoginUser loginUser = new LoginUser(
                user.getUserId(),
                user.getUsername(),
                user.getNickname(),
                user.getRole(),
                user.getDoctorId(),
                RolePermissions.of(user.getRole())
        );
        UserContext.set(loginUser);

        RequirePermission requirePermission = resolvePermission(handler);
        if (requirePermission != null && !RolePermissions.hasAny(loginUser, requirePermission.value())) {
            UserContext.clear();
            writeError(response, 403, "没有操作权限");
            return false;
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) {
        UserContext.clear();
    }

    private RequirePermission resolvePermission(Object handler) {
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return null;
        }
        RequirePermission methodAnnotation = handlerMethod.getMethodAnnotation(RequirePermission.class);
        if (methodAnnotation != null) {
            return methodAnnotation;
        }
        return handlerMethod.getBeanType().getAnnotation(RequirePermission.class);
    }

    private void writeError(HttpServletResponse response, int code, String msg) throws Exception {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":" + code + ",\"msg\":\"" + msg + "\",\"data\":null}");
    }
}
