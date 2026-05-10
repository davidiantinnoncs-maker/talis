package com.itheima.pojo;

public class StudentQueryParam {
    // 姓名
    private String name;

    //学历
    private String degree;

    //班级ID
    private Integer clazzId;

    //分页参数
    private Integer page;
    private Integer pageSize;

    public StudentQueryParam(String name, String degree, Integer clazzId, Integer page, Integer pageSize) {
        this.name = name;
        this.degree = degree;
        this.clazzId = clazzId;
        this.page = page;
        this.pageSize = pageSize;
    }

    public StudentQueryParam() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public Integer getClazzId() {
        return clazzId;
    }

    public void setClazzId(Integer clazzId) {
        this.clazzId = clazzId;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    public String toString() {
        return "StudentQueryParam{" +
                "name='" + name + '\'' +
                ", degree='" + degree + '\'' +
                ", clazzId=" + clazzId +
                ", page=" + page +
                ", pageSize=" + pageSize +
                '}';
    }
}
