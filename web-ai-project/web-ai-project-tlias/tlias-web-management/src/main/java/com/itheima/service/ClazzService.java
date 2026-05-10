package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    /*
    分页查询班级
     */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /*
    删除班级
     */
    void deleteById(Integer id);

    /*
    添加班级
     */
    void add(Clazz clazz);

    /*
    根据id查询班级信息
     */
    Clazz getInfo(Integer id);

    /*
    修改班级信息
     */
    void update(Clazz clazz);

    /*
    查询所有班级信息
     */
    List<Clazz> findAll();
}
