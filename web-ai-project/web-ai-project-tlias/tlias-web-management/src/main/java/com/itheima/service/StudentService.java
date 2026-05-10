package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    /*
    分页查询
     */
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    /*
    批量删除
     */
    void deleteByIds(List<Integer> ids);

    /*
    添加
     */
    void save(Student student);

    /*
    根据id查询
     */
    Student getInfo(Integer id);

    /*
    修改
     */
    void update(Student student);

    /*
    违纪处理
     */
    void updateViolation(Integer id, Short score);
}
