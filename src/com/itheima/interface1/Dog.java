package com.itheima.interface1;

public class Dog extends Animal implements Swim {
    public Dog() {
        super();
    }
    
    public Dog(String name, String color) {
        super(name, color);
    }
    
    @Override
    void eat() {
        System.out.println("狗吃骨");
    }
    
    @Override
    public void swim() {
        System.out.println("狗游泳");
    }
}
