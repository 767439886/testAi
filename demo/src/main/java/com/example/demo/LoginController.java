package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
@RequestMapping("/api")
public class LoginController {

    @PostMapping("/login")
    public ModelAndView login(@RequestParam String username, @RequestParam String password) {
        // 简单的登录验证
        if ("admin".equals(username) && "123456".equals(password)) {
            // 登录成功，重定向到首页
            return new ModelAndView("redirect:/index.html");
        } else {
            // 登录失败，返回错误信息
            return new ModelAndView("redirect:/login.html?error=用户名或密码错误");
        }
    }

}