package com.itheima.pojo;


import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


public class ClazzQueryParam {
    private String name;
    private Integer page;
    private Integer pageSize;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;

    public ClazzQueryParam(String name, Integer page, Integer pageSize, LocalDate begin, LocalDate end) {
        this.name = name;
        this.page = page;
        this.pageSize = pageSize;
        this.begin = begin;
        this.end = end;
    }

    public ClazzQueryParam() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public LocalDate getBegin() {
        return begin;
    }

    public void setBegin(LocalDate begin) {
        this.begin = begin;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    @Override
    public String toString() {
        return "ClazzQueryParam{" +
                "name='" + name + '\'' +
                ", page=" + page +
                ", pageSize=" + pageSize +
                ", begin='" + begin + '\'' +
                ", end='" + end + '\'' +
                '}';
    }
}
