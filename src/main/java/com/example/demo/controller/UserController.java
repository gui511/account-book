package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> user) {
        Map<String, Object> res = new HashMap<>();
        String username = user.get("username");
        String pwd = user.get("password");

        System.out.println("=======进来啦！！");
        System.out.println("username = " + username);
        System.out.println("password = " + pwd);

        if ("admin".equals(username) && "123456".equals(pwd)) {
            res.put("success", true);
            res.put("msg", "登录成功！");
        } else {
            res.put("success", false);
            res.put("msg", "账号或密码错误");
        }
        return res;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> user) {
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("msg", "注册成功");
        return res;
    }
}

