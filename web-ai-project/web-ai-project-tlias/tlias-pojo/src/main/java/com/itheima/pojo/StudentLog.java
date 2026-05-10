package com.itheima.pojo;

import java.time.LocalDateTime;

public class StudentLog {
    private Integer id;
    private LocalDateTime operateTime;
    private String info;

    public StudentLog(Integer id, LocalDateTime operateTime, String info) {
        this.id = id;
        this.operateTime = operateTime;
        this.info = info;
    }
    public StudentLog() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getOperateTime() {
        return operateTime;
    }

    public void setOperateTime(LocalDateTime operateTime) {
        this.operateTime = operateTime;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    @Override
    public String toString() {
        return "StudentLog{" +
                "id=" + id +
                ", operateTime=" + operateTime +
                ", info='" + info + '\'' +
                '}';
    }
}
