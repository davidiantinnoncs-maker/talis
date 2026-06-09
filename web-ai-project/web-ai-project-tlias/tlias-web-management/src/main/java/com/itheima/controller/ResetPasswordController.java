package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ResetPasswordController {

    private static final Logger log = LoggerFactory.getLogger(ResetPasswordController.class);

    @Autowired
    private EmpService empService;

    /**
     * 重置密码（登录前）
     * 通过用户名+姓名双重验证后重置密码
     */
    @PostMapping("/reset-password")
    public Result resetPassword(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String name = request.get("name");
        String newPassword = request.get("newPassword");

        log.info("重置密码请求，用户名：{}，姓名：{}", username, name);

        String error = empService.resetPassword(username, name, newPassword);
        if (error != null) {
            return Result.error(error);
        }
        return Result.success();
    }
}