package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("students")
@RestController


public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询,{}", studentQueryParam);

        PageResult<Student> pageResult = studentService.page(studentQueryParam);

        return Result.success(pageResult);
    }

    @DeleteMapping("{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除,{}", ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }
    @PostMapping
    public Result save(@RequestBody Student student){
        log.info("保存,{}", student);
        studentService.save(student);
        return Result.success();
    }


    //根据ID查询
    @GetMapping("{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("获取信息,{}", id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }

    //修改
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改,{}", student);
        studentService.update(student);
        return Result.success();
    }
    //违纪处理（修改）
    @PutMapping("violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Short score){
        log.info("修改,{}", id);
        studentService.updateViolation(id, score);
        return Result.success();
    }

}
