package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.LogsMapper;
import com.itheima.pojo.LogsQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.LogsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogsServiceImpl implements LogsService{

    @Autowired
    private LogsMapper logsMapper;
    @Override
    public PageResult<LogsQueryParam> page(Integer page, Integer pageSize, Integer operateEmpId, String operateEmpName, String beginTime, String endTime, String className, String methodName) {
        PageHelper.startPage(page, pageSize);
        List<LogsQueryParam> logList = logsMapper.page(operateEmpId, operateEmpName, beginTime, endTime, className, methodName);
        Page<LogsQueryParam> pageResult = (Page<LogsQueryParam>) logList;
        return new PageResult<>(pageResult.getTotal(), pageResult.getResult());
    }
}
