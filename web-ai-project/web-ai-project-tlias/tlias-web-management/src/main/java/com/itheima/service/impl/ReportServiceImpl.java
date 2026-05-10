package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.DegreeOption;
import com.itheima.pojo.GenderOption;
import com.itheima.pojo.JobOption;
import com.itheima.pojo.StudentOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;


    @Override
    public JobOption getEmpJobData() {
        //调用Mapper接口中的方法 从数据库查询员工职位分布的统计数据 其中包含多个Map集合
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        //从每个Map集合当提取键为'pos' 和 'num'的值
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<GenderOption> getEmpGenderData() {
        List<Map<String, Object>> list = empMapper.countEmpGenderData();
        List<GenderOption> result = new ArrayList<>();
        for (Map<String, Object> dataMap : list) {
            result.add(new GenderOption(
                    (String) dataMap.get("name"),
                    dataMap.get("value")
            ));
        }
        return result;
    }


    @Override
    public List<DegreeOption> getStudentDegreeData() {
        List<Map<String, Object>> list = studentMapper.countStudentDegreeData();
        // 转换为对象数组格式
        List<DegreeOption> result = new ArrayList<>();
        for (Map<String, Object> dataMap : list) {
            String name = (String) dataMap.get("degree");
            Object value = dataMap.get("num");
            result.add(new DegreeOption(name, value));
        }

        return result;
    }

    @Override
    public StudentOption getStudentCountData() {
        //调用Mapper接口中的方法 从数据库查询员工职位分布的统计数据 其中包含多个Map集合
        List<Map<String, Object>> list = studentMapper.countStudentCountData();
        //从每个Map集合当提取键为'pos' 和 'num'的值
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("clazzName")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new StudentOption(clazzList, dataList);
    }
}
