package com.itheima.test;

/**
 * alt+（fn）+insert快速生成构造函数和方法
 * tab+tab+回车可以生成空参构造方法
 * */

public class Student {
    private String id;
    private String name;
    private int age;
    
    public Student() {
    }
    
    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(final String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(final int age) {
        this.age = age;
    }
}
