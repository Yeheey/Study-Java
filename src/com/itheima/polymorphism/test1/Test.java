package com.itheima.polymorphism.test1;

/**
 * 多态 （弊端：不能用子类特有 但是可以强制转换为子类类型再调用）
 * 变量调用：编译/运行 看左边
 * 方法调用：编译看左 运行看右
 *
 * 自动转换（子->父） 子类对象赋值给父类的变量
 * 强制类型转换(父->子)  子类 对象变量 = （子类）父类类型的变量
 * */
public class Test {
    
    static void main() {
        // 多态 创建对象
        Fu fu = new Zi();
        System.out.println(fu.name); // 父类的变量
        
        fu.show(); // ⭐调用到子类的方法
        
        fu.fuShow();
        // fu.ziShow; 报错 - 不能调用子类特有方法
        // Zi.show();
        
        // 强制转换即可
        Zi z = (Zi) fu;
        z.ziShow();
        
        
        // 只能转化上一个继承的父类 不能跨继承类
        Ye ye = new Fu();
        // 需要判断一下 ye是不是父类类型
        if (ye instanceof Fu) {
            // 再做转化
            Fu ff = (Fu) ye;
        } else {
            System.out.println("确认类型 再转化");
        }
    }
}
