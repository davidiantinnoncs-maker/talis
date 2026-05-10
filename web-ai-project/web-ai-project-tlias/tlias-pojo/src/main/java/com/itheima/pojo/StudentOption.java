package com.itheima.pojo;

import java.util.List;

public class StudentOption {
    private List clazzList;
    private List dataList;

    public StudentOption(List clazzList, List dataList) {
        this.clazzList = clazzList;
        this.dataList = dataList;
    }
    public StudentOption() {
    }

    public List getClazzList() {
        return clazzList;
    }

    public void setClazzList(List clazzList) {
        this.clazzList = clazzList;
    }

    public List getDataList() {
        return dataList;
    }

    public void setDataList(List dataList) {
        this.dataList = dataList;
    }

    @Override
    public String toString() {
        return "StudentOption{" +
                "clazzList=" + clazzList +
                ", dataList=" + dataList +
                '}';
    }
}
