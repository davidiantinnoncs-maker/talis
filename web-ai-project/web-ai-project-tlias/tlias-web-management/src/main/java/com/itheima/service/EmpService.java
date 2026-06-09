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

    // 修改密码（不需要原密码）
    void updatePassword(Integer id, String newPassword);

    /**
     * 员工注册
     * @param emp
     */
    void register(Emp emp) throws Exception;

    /**
     * 重置密码（登录前），通过用户名+姓名验证后重置
     * @param username 用户名
     * @param name 姓名
     * @param newPassword 新密码
     * @return 错误信息，null 表示成功
     */
    String resetPassword(String username, String name, String newPassword);
}
