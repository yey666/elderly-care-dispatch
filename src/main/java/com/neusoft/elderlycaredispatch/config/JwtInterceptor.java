package com.neusoft.elderlycaredispatch.config;

import com.neusoft.elderlycaredispatch.common.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 如果是预检请求（OPTIONS），直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 2. 从请求头中获取 Token（前端一般放在 Authorization 字段中，格式为 Bearer xxxx）
        String token = request.getHeader("Authorization");

        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7); // 去掉 "Bearer " 前缀
            Claims claims = jwtUtil.parseToken(token);

            if (claims != null) {
                // 解析成功，把用户信息放进 request 作用域，后续 Controller 可以直接取
                request.setAttribute("userId", claims.get("userId"));
                request.setAttribute("role", claims.get("role"));
                return true; // 放行
            }
        }

        // 3. 验证失败，拦截并返回 401 错误
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write("{\"code\": 401, \"message\": \"未登录或登录已过期，请重新登录\", \"data\": null}");
        return false;
    }
}