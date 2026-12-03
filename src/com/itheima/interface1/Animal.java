package com.itheima.interface1;

public abstract class Animal {
    private String name;
    private String color;
    
    public Animal() {
    }
    
    public Animal(String name, String color) {
        this.name = name;
        this.color = color;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(final String color) {
        this.color = color;
    }
    
    void show() {
        System.out.println("name" + name + "color" + color);
    }
    
    abstract void eat();
}
