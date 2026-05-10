package com.itheima.controller;


import com.itheima.anno.Log;
import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/depts")
@RestController
public class DeptController {

    private static final Logger log = LoggerFactory.getLogger(DeptController.class);


    @Autowired
    private DeptService deptService;

    //查询所有部门数据
    @GetMapping
    public Result list(){
       //System.out.println("查询所有部门数据");
        log.info("查询所有部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    //删除部门数据
    //方法一：基于HttpServletRequest对象获取参数
    /*@DeleteMapping("/depts")
    public Result delete(HttpServletRequest  request){
        String idStr = request.getParameter("id");
        int id = Integer.parseInt(idStr);
        System.out.println("删除部门数据"+id);
        return Result.success();
    }*/
    //方法二：@RequestParam获取参数
    /*@DeleteMapping("/depts")
    public Result delete(@RequestParam(value = "id",required = false) Integer id){
        System.out.println("删除部门数据"+id);
        return Result.success();
    }*/
    //方法三：省略@RequestParam（前端请求参数名和服务器端方法名一致）
    @Log
    @DeleteMapping
    public Result delete(Integer id){
/*
        System.out.println("删除部门数据"+id);
*/
        log.info("删除部门数据{}",id);
        deptService.deleteById(id);
        return Result.success();
    }

    @Log
    //添加部门数据
    @PostMapping
    public Result add(@RequestBody Dept dept){ //@RequestBody将请求体中的JSON数据封装为Dept对象
        /*System.out.println("添加部门数据"+dept);*/
        log.info("添加部门数据{}",dept);
        deptService.insert(dept);
        return Result.success();
    }

    //根据id查询部门数据
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        /*System.out.println("查询部门数据"+id);*/
        log.info("查询部门数据{}",id);

        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }


    @Log
    //修改部门数据
    @PutMapping
    public Result update(@RequestBody Dept dept){
        System.out.println("修改部门数据"+dept);
        deptService.update(dept);
        return Result.success();
    }
}
