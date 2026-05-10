package com.itheima.service;


import com.itheima.pojo.LogsQueryParam;
import com.itheima.pojo.PageResult;

public interface LogsService {
    /*
    分页查询日志信息
     */
    PageResult<LogsQueryParam> page(Integer page, Integer pageSize, Integer operateEmpId, String operateEmpName, String beginTime, String endTime, String className, String methodName);
}
