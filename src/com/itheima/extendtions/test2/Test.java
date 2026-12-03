package com.itheima.extendtions.test2;

public class Test {
    static void main() {
        Zi z = new Zi();
        z.ziShow();
    }
}

class Ye {
    String name = "Ye";
}

class Fu {
    String name = "Fu";
}

class Zi extends Fu {
    String name = "Zi";
    
    /**
     * 最多访问到父类
     * 爷爷类访问不到
     * */
    public void ziShow() {
        String name = "ziShow";
        System.out.println(name);// 就近原则 ziShow
        System.out.println(this.name); // 方法里的 Zi
        System.out.println(super.name); // 找父类的 Fu
    }
}
