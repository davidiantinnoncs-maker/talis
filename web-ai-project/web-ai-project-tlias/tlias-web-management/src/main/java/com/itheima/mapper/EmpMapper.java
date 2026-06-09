package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import org.apache.ibatis.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.PublicKey;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {


    Logger log = LoggerFactory.getLogger(EmpMapper.class);

    //原始分页查询
    /*// 查询总记录数
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id ")
    public long count();

    // 分页查询
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{start},#{pageSize}")
    public List<Emp> page(Integer start, Integer pageSize);*/
    /*@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc")*/
    public List<Emp> page(EmpQueryParam empQueryParam);

    //添加员工基本信息
    @Options(useGeneratedKeys = true, keyProperty = "id" )// 设置主键回填
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime});")
    void insert(Emp emp);


    //根据ID批量删除员工基本信息
    void deleteByIds(List<Integer> ids);

    //根据ID查询员工基本信息
    Emp getById(Integer id);

    //修改员工基本信息
    void updateById(Emp emp);

    /*
    查询统计各个职位的员工人数
     */
    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();

    /*
    查询统计各个性别的员工人数
     */
    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData();


    /*
    查询所有员工信息
     */
    @Select("select id, name from emp order by id")
    List<Emp> list();

    /**
     * 根据用户名查询员工（用于登录验证）
     * @param username
     * @return
     */
    @Select("select id,username,password,name from emp where username = #{username}")
    Emp selectByUsername(String username);

    /**
     * 修改密码
     * @param emp
     */
    @Update("UPDATE emp SET password = #{password}, update_time = #{updateTime} WHERE id = #{id}")
    void update(Emp emp);

    /**
     * 员工注册（新增员工，含密码）
     * @param emp
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, password, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username}, #{password}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void register(Emp emp);
}
