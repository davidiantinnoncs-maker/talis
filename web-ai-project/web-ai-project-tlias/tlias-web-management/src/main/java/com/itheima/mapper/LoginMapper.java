package com.itheima.mapper;

import com.itheima.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginMapper {

    /**
     * 根据用户名和密码查询员工
     * @param username 用户名
     * @param password 密码
     * @return 员工信息
     */
    @Select("select id,username,name from emp where username=#{username} and password=#{password}")
    Emp login(String username, String password);



}
