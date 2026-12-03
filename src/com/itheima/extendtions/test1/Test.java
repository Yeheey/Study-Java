package com.itheima.extendtions.test1;

/**
 * 1.如何设计继承？-- 抽取共性的内容不断向上抽取
 * 2.支持单继承,不可多继承,但是可以多层继承;
 *   ~ 直接继承 、 间接继承  都继承于 Object 类
 * */

/**
 1. 继承中成员方法的特点：
 ● 书写规则：抽取子类中共性的行为
 ● 调用规则：就近原则
 this调用：先访问本类，再访问父类
 super调用：直接访问父类
 
 2. 什么是方法重写？
 ● 在继承体系中，子类出现了和父类中一模一样的方法声明
 我们就称子类的这个方法是重写的方法
 ● 重写的方法上需要加@Override注解，校验重写的语法是否正确
 
 3. 什么时候使用方法重写？
 ● 当父类的方法不能满足子类要求的时候，需要进行方法重写
 
 4. 重写方法有哪些基本要求？
 ● 子类重写的方法声明跟父类保持一致
 ● private私有方法、static静态方法、final最终方法不能被重写
 */

public class Test {
    static void main() {
        // 创建学生对象
        Student s = new Student();
        s.name = "学生1";
        s.age = 19;
        s.grade = "一年级";
        
        System.out.println(s.name + "," + s.age + "," + s.grade);
        
        s.eat();
        s.study();
        
        // 创建老师对象
        Teacher t = new Teacher();
        t.name = "老师1";
        t.age = 23;
        t.subject = "六年级";
        
        System.out.println(t.name + "," + t.age + "," + t.subject);
        
        t.eat();
        t.teach();
    }
    
}
