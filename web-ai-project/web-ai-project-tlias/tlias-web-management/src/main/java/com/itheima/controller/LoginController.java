package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class LoginController {
    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private EmpService empservice;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("员工登录，数据：{}", emp);
        LoginInfo info =empservice.login(emp);
        if (info != null){
            return Result.success(info);
        }else{
            return Result.error("用户名或密码错误");
        }
    }

    /**
     * 员工注册
     */
    @PostMapping("/emp/register")
    public Result register(@RequestBody Emp emp) {
        log.info("员工注册，数据：{}", emp);
        try {
            empservice.register(emp);
            return Result.success();
        } catch (Exception e) {
            log.error("注册失败：{}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
}
