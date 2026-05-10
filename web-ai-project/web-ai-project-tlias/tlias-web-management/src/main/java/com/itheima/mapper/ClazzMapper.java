package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/*
 * 班级信息管理
 */
@Mapper
public interface ClazzMapper {
    /*
    查询总记录数
     */
    /*@Select("select count(*) from clazz c left join emp e on c.master_id = e.id;")
    public int count();*/

//  /*  @Select("select c.*,e.name masterName from clazz c left join emp e on c.master_id = e.id " +
//            "order by c.update_time desc  limit  #{start},#{pageSize}; ")
//    public List<Clazz> list(Integer start, Integer pageSize);*/
    //@Select("select c.*,e.name masterName from clazz c left join emp e on c.master_id = e.id order by c.create_time desc")
    public List<Clazz> page(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    /*上为数据库字段名称，下为实体类属性名称*/
    @Options(useGeneratedKeys = true, keyProperty = "id")// 设置主键回填
    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,create_time,update_time) " +
             "values (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);


    Clazz getById(Integer id);

    void updateById(Clazz clazz);

    Clazz getByName(String name);


    List<Clazz> findAll();
}
