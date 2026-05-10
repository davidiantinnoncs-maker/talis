package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface EmpService {

    // 分页查询
    // 参数：当前页，每页记录数
/*
    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
*/
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /*/**
     * 保存员工信息
     * @param emp
     * @return
     */
    void save(Emp emp) throws Exception;

    /**
     * 删除员工信息
     * @param ids
     */
    void delete(List<Integer> ids);

    /*
    * 根据id查询员工信息
     */
    Emp getInfo(Integer id);

    /**
     * 更新员工信息
     * @param emp
     */
    void update(Emp emp);

    /**
     * 查询员工列表
     * @return
     */
    List<Emp> list();

    /**
     * 员工登录
     * @param emp
     * @return
     */
    LoginInfo login(Emp emp);

    // 修改密码

    void updatePassword(Integer id, String oldPassword, String newPassword);
}
