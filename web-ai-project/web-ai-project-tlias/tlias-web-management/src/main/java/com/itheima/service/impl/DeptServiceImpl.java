package com.itheima.service.impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);

    }

    @Override
    public void insert(Dept dept) {
        //补全数据
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //调用Mapper接口方法添加部门
        deptMapper.insert(dept);
    }

    @Override
    public Dept findById(Integer id) {
        //调用Mapper接口方法查询部门
        return deptMapper.findById(id);
    }

    @Override
    public void update(Dept dept) {
        //补全数据
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
