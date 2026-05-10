package com.itheima.mapper;

import com.itheima.pojo.LogsQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LogsMapper {

    /**
     * 查询所有操作日志列表
     * @param operateEmpId 操作员工ID
     * @param operateEmpName 操作员工姓名
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @param className 类名
     * @param methodName 方法名
     * @return 操作日志列表
     */
    List<LogsQueryParam> page(Integer operateEmpId, String operateEmpName, String beginTime, String endTime, String className, String methodName);
}
