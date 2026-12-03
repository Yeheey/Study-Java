package com.itheima.interface1;

public class Frog extends Animal implements Swim {
    // 继承动物类  接上Swim接口
    
    public Frog() {
    
    }
    
    public Frog(String name, String color) {
        super(name, color);
    }
    
    @Override
    void eat() {
        System.out.println("青蛙吃饭");
    }
    
    @Override
    public void swim() {
        System.out.println("青蛙蛙泳");
    }
    
}
