package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    //方式一：手动创建一个结果映射
    /*@Results(id = "deptMap", value = {
            @Result(id = true, property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "createTime", column = "create_time"),
            @Result(property = "updateTime", column = "update_time")
    })*/

    //方式二：使用起别名
    // 查询所有部门信息
    @Select("select id, name, create_time createTime, update_time updateTime from dept  order by update_time desc ")
    List<Dept> findAll();

    //根据id删除部门
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    //添加部门
    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")//#{封装对象Dept的属性名}
    void insert(Dept dept);


    //根据id查询部门
    @Select("select id, name, create_time createTime, update_time updateTime from dept where id = #{id}")
    Dept findById(Integer id);

    //修改部门
    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
