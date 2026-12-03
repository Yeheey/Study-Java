package com.itheima.test;


import java.util.Scanner;

public class StringDemo3 {
    static void main() {
        String name = "zhangsan";
        String encryption1 = StringUtils.encryption(name);
    }
    
    public static class LotterySystem {
        
        public static void main(String[] args) {
            /* 判断用户输入的彩票号码是否和系统生成的彩票号码一致
            彩票中奖案例，生成一个7位的随机数表示彩票号码，键盘录入一个7位数表示用户购买的彩票*/
            // 1.生成一个7位的随机数表示彩票号码
            int num = (int) (Math.random() * 10000000);
            // 2.键盘录入一个7位数表示用户购买的彩票
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入7位数的彩票号码:");
            int inputNum = sc.nextInt();
            // 3.判断用户输入的彩票号码是否和系统生成的彩票号码一致
            if (inputNum == num) {
                System.out.println("恭喜你，中奖了!");
            } else {
                System.out.println("很遗憾，没有中奖!");
            }
        }
        
        public static class SnakeGame {
        }
    }
}
