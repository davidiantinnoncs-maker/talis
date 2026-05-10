package com.itheima.pojo;

public class DegreeOption {
    private String name;
    private Object value;

    public DegreeOption(String name, Object value) {
        this.name = name;
        this.value = value;
    }
    public DegreeOption() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "DegreeOption{" +
                "name='" + name + '\'' +
                ", value=" + value +
                '}';
    }
}
