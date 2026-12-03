package com.itheima.extendtions.test1;

public class Teacher extends Person {
    // 写子类特有的东西
    String subject;
    
    public void teach() {
        System.out.println("教书");
    }
}
