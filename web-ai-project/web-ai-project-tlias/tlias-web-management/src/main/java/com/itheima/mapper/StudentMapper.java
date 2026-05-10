package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    /*
    分页查询
     */
    public List<Student> page(StudentQueryParam studentQueryParam);

    /*
    批量删除
     */
    void deleteByIds(List<Integer> ids);

    /*
    新增保存
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into student(name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, create_time, update_time) " +
            "VALUES (#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId},#{createTime},#{updateTime}) ")
    void save(Student student);

    /*
    根据id查询
     */
    Student getById(Integer id);

    /*
    修改
     */
    void updateByStudentId(Student student);

    /*
    修改学生违规分数
     */
    void updateViolation(Integer id, Short score);

    /*
    查询学生学历数据
     */
    @MapKey("degree")
    List<Map<String, Object>> countStudentDegreeData();

    /*
    查询学生数量
     */
    @MapKey("clazzName")
    List<Map<String, Object>> countStudentCountData();
}
