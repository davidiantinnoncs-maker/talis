package com.itheima.pojo;

public class LogsQueryParam {
    private Integer id;
    private Integer operateEmpId;
    private String operateTime;
    private String className;
    private String methodName;
    private String methodParams;
    private String returnValue;
    private Integer costTime;
    private String operateEmpName;

    public LogsQueryParam(Integer id, Integer operateEmpId, String operateTime, String className, String methodName, String methodParams, String returnValue, Integer costTime, String operateEmpName) {
        this.id = id;
        this.operateEmpId = operateEmpId;
        this.operateTime = operateTime;
        this.className = className;
        this.methodName = methodName;
        this.methodParams = methodParams;
        this.returnValue = returnValue;
        this.costTime = costTime;
        this.operateEmpName = operateEmpName;
    }

    public LogsQueryParam() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOperateEmpId() {
        return operateEmpId;
    }

    public void setOperateEmpId(Integer operateEmpId) {
        this.operateEmpId = operateEmpId;
    }

    public String getOperateTime() {
        return operateTime;
    }

    public void setOperateTime(String operateTime) {
        this.operateTime = operateTime;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public String getMethodParams() {
        return methodParams;
    }

    public void setMethodParams(String methodParams) {
        this.methodParams = methodParams;
    }

    public String getReturnValue() {
        return returnValue;
    }

    public void setReturnValue(String returnValue) {
        this.returnValue = returnValue;
    }

    public Integer getCostTime() {
        return costTime;
    }

    public void setCostTime(Integer costTime) {
        this.costTime = costTime;
    }

    public String getOperateEmpName() {
        return operateEmpName;
    }

    public void setOperateEmpName(String operateEmpName) {
        this.operateEmpName = operateEmpName;
    }

    @Override
    public String toString() {
        return "LogQueryParam{" +
                "id=" + id +
                ", operateEmpId=" + operateEmpId +
                ", operateTime='" + operateTime + '\'' +
                ", className='" + className + '\'' +
                ", methodName='" + methodName + '\'' +
                ", methodParams='" + methodParams + '\'' +
                ", returnValue='" + returnValue + '\'' +
                ", costTime=" + costTime +
                ", operateEmpName='" + operateEmpName + '\'' +
                '}';
    }
}
