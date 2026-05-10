package com.itheima.service;

import com.itheima.pojo.DegreeOption;
import com.itheima.pojo.GenderOption;
import com.itheima.pojo.JobOption;
import com.itheima.pojo.StudentOption;

import java.util.List;
import java.util.Map;


public interface ReportService {
    /*
    * 获取各单位员工人数
     */
    JobOption getEmpJobData();

    /*
    * 获取员工性别数据
     */
    List<GenderOption> getEmpGenderData();

    /*
    * 获取学生学历数据
     */
    List<DegreeOption> getStudentDegreeData();

    /**
     * 获取学生数量数据
     *
     * @return
     */
    StudentOption getStudentCountData();
}
