package com.example.quantabackend;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController

public class LoginController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");

        User user = userMapper.findByUsername(username);

        Map<String, Object> response = new HashMap<>();
        if (user == null) {
            response.put("code", 401);
            response.put("msg", "账号不存在");
        } else if (!user.getPassword().equals(password)) {
            response.put("code", 401);
            response.put("msg", "密码错误");
        } else {
            response.put("code", 200);
            response.put("msg", "OK");
            Map<String, String> data = new HashMap<>();
            data.put("token", JwtUtil.generateToken(username));
            response.put("data", data);
        }
        return response;
    }
    // 注册接口
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");

        // 先看看重名没有
        User existUser = userMapper.findByUsername(username);
        Map<String, Object> response = new HashMap<>();

        if (existUser != null) {
            response.put("code", 400);
            response.put("msg", "用户名已存在");
        } else {
            userMapper.insertUser(username, password);
            response.put("code", 200);
            response.put("msg", "注册成功");
        }
        return response;
    }
    // 退出登录
    @PostMapping("/logout")
    public Map<String, Object> logout() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("msg", "退出成功");
        return response;
    }
}
