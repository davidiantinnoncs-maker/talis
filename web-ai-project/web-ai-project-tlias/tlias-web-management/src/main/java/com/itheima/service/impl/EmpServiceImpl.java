package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    private static final Logger log = LoggerFactory.getLogger(EmpServiceImpl.class);
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
    //原始分页查询
    /*@Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {

        //1.调用Mapper查询总记录数
        long total = empMapper.count();

        //2.调用Mapper查询结果列表
        //计算页码开始索引
        Integer start = (page - 1) * pageSize;
        //方法传递的第一个参数是页码开始的索引
        List<Emp> rows = empMapper.page(start, pageSize);

        //3.封装PageResult并返回
        return new PageResult<Emp>(total, rows);
    }*/

    //基于pageHelper分页查询
    /*public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {

        //1.设置分页参数
        PageHelper.startPage(page, pageSize);

        //2.执行查询
        List<Emp> rows = empMapper.page(name, gender, begin, end) ;

        //3.解析查询结果，并封装
        Page<Emp> pageResult = (Page<Emp>) rows;

        return new PageResult<Emp>(pageResult.getTotal(), pageResult.getResult());
    }*/
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        // 1. 设置分页参数（页码、每页条数）
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        // 2. 执行条件查询
        List<Emp> rows = empMapper.page(empQueryParam);

        // 3. 封装Page信息
        Page<Emp> pageResult = (Page<Emp>) rows;

        return new PageResult<>(pageResult.getTotal(), pageResult.getResult());
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(Emp emp) throws Exception {

        try {
            //1.保存员工的基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);


            //2.保存员工工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)){
                //遍历集合，为empExprList中的每个EmpExpr设置empId
                for (EmpExpr empExpr : exprList) {
                    empExpr.setEmpId(emp.getId());
                }
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"添加员工"+emp);
            empLogService.insertLog(empLog);
        }


    }

    /**
     * 删除员工
     * @param ids
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {

        //1.批量删除员工信息
        empMapper.deleteByIds(ids);

        //2.批量删除员工工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    /*
    * 根据员工id查询员工信息
     */
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }


    /*
    * 修改员工信息
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //根据ID更新员工的基本信息
        //更新修改时间
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //1.先删除员工的工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));

        //2.添加员工工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)){
            //遍历集合，为empExprList中的每个EmpExpr设置empId
            for (EmpExpr empExpr : exprList) {
                empExpr.setEmpId(emp.getId ());
            }
            empExprMapper.insertBatch(exprList);
        }

    }

    @Override
    public List<Emp> list() {
        return empMapper.list();
    }

    @Override
    public LoginInfo login(Emp emp) {
        //1.调用Mapper接口查询用户名和密码
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        //2.判断是否存在这个员工，如果存在组装登录信息
        if (e != null) {
            log.info("员工登录成功：{}", e);
            //生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt);
        }
        //3.如果返回不存在，则返回null
        return null;
    }

    @Transactional
    @Override
    public void updatePassword(Integer id, String oldPassword, String newPassword) {
        // 查询员工信息
        Emp emp = empMapper.getById(id);
        if (emp == null) {
            throw new RuntimeException("员工不存在");
        }

        // 验证原密码是否正确（直接比较明文密码）
        if (!oldPassword.equals(emp.getPassword())) {
            throw new RuntimeException("原密码错误");
        }

        // 直接设置新密码（不加密）
        emp.setPassword(newPassword);
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
    }

}





