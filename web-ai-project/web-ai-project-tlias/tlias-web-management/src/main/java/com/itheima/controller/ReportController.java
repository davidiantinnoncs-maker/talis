package com.itheima.controller;


import com.itheima.pojo.*;
import com.itheima.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/report")
public class ReportController {
    private static final Logger log = LoggerFactory.getLogger(ReportController.class);

    @Autowired
    private ReportService reportService;
/*
 * 员工入职部门人数
 */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("查询员工入职各单位人数");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    /*
     * 班级人数统计
     */
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        log.info("班级人数统计");
        StudentOption studentOption = reportService.getStudentCountData();
        return Result.success(studentOption);
    }
    /*
    * 统计员工性别信息
     */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别信息");
        List<GenderOption> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    /*
    * 学生学历信息
     */
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("统计学生学历信息");
        List<DegreeOption> degreeOption = reportService.getStudentDegreeData();
        return Result.success(degreeOption);
    }

}
