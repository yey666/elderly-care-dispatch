package com.neusoft.elderlycaredispatch.controller;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.neusoft.elderlycaredispatch.common.BizException;
import com.neusoft.elderlycaredispatch.common.JwtUtil;
import com.neusoft.elderlycaredispatch.common.Result;
import com.neusoft.elderlycaredispatch.entity.SysUser;
import com.neusoft.elderlycaredispatch.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "系统认证")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private SysUserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "账号密码登录")
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String username, @RequestParam String password) {
        // 1. 查用户
        SysUser user = userService.getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (user == null) {
            throw new BizException("用户名或密码错误");
        }

        // ===== 调试打印区 =====
        System.out.println("=== 前端传来的密码: " + password);
        System.out.println("=== 数据库里的密文: " + user.getPassword());
        boolean isMatch = BCrypt.checkpw(password, user.getPassword());
        System.out.println("=== 密码匹配结果: " + isMatch);

        // 2. 校验密码（比对明文和密文）
        // 注意：刚才在数据库里插入的 123456 的密文，Hutool 的 BCrypt.checkpw 可以完美校验
        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new BizException("用户名或密码错误");
        }

        // 3. 生成 Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());

        // 4. 封装返回结果
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("role", user.getRole());
        map.put("realName", user.getRealName());

        return Result.success(map);
    }
    @Operation(summary = "临时生成密码密文（仅供测试）")
    @GetMapping("/genPwd")
    public Result<String> genPwd(@RequestParam String pwd) {
        return Result.success(cn.hutool.crypto.digest.BCrypt.hashpw(pwd, cn.hutool.crypto.digest.BCrypt.gensalt()));
    }
}