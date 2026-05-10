package com.itheima.controller;

import com.itheima.pojo.LogsQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.LogsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/*
 * 日志信息分页查询
 */
@RestController
@RequestMapping("/log")
public class LogsController {
    private static final Logger log = LoggerFactory.getLogger(LogsController.class);
    @Autowired
    private LogsService logsService;
    /**
     * 分页查询操作日志列表
     * @param page 页码
     * @param pageSize 每页大小
     * @param operateEmpId 操作员工ID
     * @param operateEmpName 操作员工姓名
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @param className 类名
     * @param methodName 方法名
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       @RequestParam(required = false) Integer operateEmpId,
                       @RequestParam(required = false) String operateEmpName,
                       @RequestParam(required = false) String beginTime,
                       @RequestParam(required = false) String endTime,
                       @RequestParam(required = false) String className,
                       @RequestParam(required = false) String methodName) {
        // 调用服务层进行分页查询
        PageResult<LogsQueryParam> pageResult = logsService.page(page, pageSize, operateEmpId, operateEmpName, beginTime, endTime, className, methodName);
        return Result.success(pageResult);
    }
}
