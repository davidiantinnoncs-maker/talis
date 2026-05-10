package com.itheima.service.impl;

import com.itheima.mapper.StudentLogMapper;
import com.itheima.pojo.StudentLog;
import com.itheima.service.StudentLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentLogServiceImpl implements StudentLogService {

    @Autowired
    private StudentLogMapper studentLogMapper;
    @Override
    public void insertLog(StudentLog studentLog) {
        //调用Mapper接口添加新增日志
        studentLogMapper.insert(studentLog);
    }
}
