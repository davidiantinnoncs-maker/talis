package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    private static final Logger log = LoggerFactory.getLogger(ClazzServiceImpl.class);
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {


        //基于pageHelper分页查询
        //1.设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());

        //2.执行查询
        List<Clazz> clazzList = clazzMapper.page(clazzQueryParam);

        // 添加调试日志
        System.out.println("查询到的班级数量: " + clazzList.size());
        for(Clazz clazz : clazzList) {
            System.out.println("班级详情: " + clazz);
        }

        //3.解析查询结果，并封装
        Page<Clazz> p = (Page<Clazz>) clazzList;
        return new PageResult<Clazz>(p.getTotal(), p.getResult());
    }

    @Override
    public void deleteById(Integer id) {
        //根据ID删除班级信息
        clazzMapper.deleteById(id);
    }

    @Override
    public void add(Clazz clazz) {

        log.info("添加班级：{}", clazz);

        //1.保存班级信息，并更新修改日期
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        // 执行插入操作
        clazzMapper.insert(clazz);

    }

    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getById(id);
    }


    @Override
    public void update(Clazz clazz) {
        //更新修改日期
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }



}
