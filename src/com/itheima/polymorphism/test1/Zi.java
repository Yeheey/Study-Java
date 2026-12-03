package com.itheima.polymorphism.test1;

public class Zi extends Fu {
    String name = "Zi";
    
    void ziShow() {
        System.out.println("子类的ziShow调用");
    }
    
    @Override
        // 重写父类方法
    void show() {
        System.out.println("子类的show调用");
    }
}
