package com.itheima.algorithm.sort;

// 递归：求n阶乘
public class Factorial {
    
    public static int factorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    public static void main(String[] args) throws Exception {
        int result = factorial(5);
        System.out.println(result);
    }
}
