package com.itheima.interface1;

public class Rabbit extends Animal {
    public Rabbit() {
    }
    
    public Rabbit(String name, String color) {
        super(name, color);
    }
    
    @Override
    void eat() {
        System.out.println("兔子吃草");
    }
}
