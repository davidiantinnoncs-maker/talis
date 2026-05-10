package com.itheima.controller;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@RestController
@RequestMapping("/emps")
public class EmpController {
    private static final Logger log = LoggerFactory.getLogger(EmpController.class);


    @Autowired
    private EmpService empService;

    // 分页查询
    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam (defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-mm-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-mm-dd") LocalDate end) {
        log.info("分页查询，参数：{}，{},{},{},{},{}", page, pageSize, name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);
        return Result.success(pageResult);
    }*/


    // 分页查询
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页查询：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    //新增员工
    @PostMapping
    public Result save(@RequestBody Emp emp) throws Exception {
        log.info("新增员工，数据：{}", emp);
        empService.save(emp);
        return Result.success();

    }

    //删除员工
    /*@DeleteMapping
    public Result delete(Integer[] ids){
        log.info("删除员工，ids：{}", Arrays.toString(ids));
        *//*empService.delete(ids);*//*
        return Result.success();
    }*/
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工，ids：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /*
    * 根据ID员工信息查询
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
    log.info("查询员工信息，id：{}", id);
    Emp emp = empService.getInfo(id);
    return Result.success(emp);
    }

    // 修改员工
    // @RequestBody 将请求体中的JSON数据封装为Emp对象
    @PutMapping
    public Result update(@RequestBody Emp  emp){
        log.info("更新员工信息:{}", emp);
        empService.update(emp);
        return Result.success();
    }
    // 获取所有员工列表（用于下拉选择）
    @GetMapping("/list")
    public Result list() {
        log.info("获取员工列表");
        List<Emp> empList = empService.list();
        return Result.success(empList);
    }
    /**
     * 修改员工密码
     */
    @PutMapping("/changePassword/{id}")
    public Result updatePassword(@PathVariable Integer id,
                                 @RequestBody PasswordUpdateRequest request) {
        try {
            log.info("修改密码，用户ID: {}, 请求参数: {}", id, request);
            empService.updatePassword(id, request.getOldPassword(), request.getNewPassword());
            log.info("密码修改成功，用户ID: {}", id);
            return Result.success();
        } catch (Exception e) {
            log.error("修改密码失败，用户ID: {}, 错误信息: {}", id, e.getMessage(), e);
            return Result.error(e.getMessage());
        }
    }


}
