package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentLog;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentLogService;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private StudentLogService studentLogService;
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        //1.设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        //2.执行条件查询
        List<Student> rows = studentMapper.page(studentQueryParam);

        //3.封装Page信息
        Page<Student> pageResult = (Page<Student>) rows;

        return new PageResult<>(pageResult.getTotal(), pageResult.getResult());
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        //根据ID批量删除学生信息
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void save(Student student) {
        //补全信息
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        //调用Mapper接口添加
        studentMapper.save(student);

        //记录操作日志
        StudentLog studentLog = new StudentLog( null,LocalDateTime.now(),"添加学生"+student);
        studentLogService.insertLog(studentLog);
        }

    @Override
    public Student getInfo(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        //补全信息
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateByStudentId(student);
    }

    @Override
    public void updateViolation(Integer id, Short score) {
        //补全信息
        studentMapper.updateViolation(id,score);
    }


}


