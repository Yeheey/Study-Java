package com.huawei;

import java.util.*;

public class v260712_2 {
    /*
        【查找满足条件的数据包】--【单调栈】
        题目描述
        在数据包传输系统中，为了优化网络带宽利用率，系统需要对数据包序列进行处理，找出每个数据包右侧第一个满足某些条件、优先级更高的数据包。
        每个数据包的格式为：<priority>:<weight>，其中：
    <priority> 是数据包的优先级（正整数，1 ≤ priority ≤ 10^5，数值越大优先级越高）
    <weight> 是数据包的权重（正整数，1 ≤ weight ≤ 10^5）
        系统需要按照以下规则处理数据包：搜索整个数据包序列（从左到右），对于每个数据包，找出其右侧第一个同时满足如下条件的数据包：
        条件1：目标数据包的 priority 必须大于当前数据包的 priority
        条件2：目标数据包的 weight 必须等于当前数据包的 weight
        请编写一个方法，实现数据包右侧第一个满足条件的数据包查找功能。
        
        输入描述
        参数 packets：数据包内容，长度为 n（正整数，1 ≤ n ≤ 10^5）的数组，每个元素为 [priority, weight]。
        
        输出描述
        右侧第一个满足条件的数据包 ID 组成的数组序列；数据包 ID 是其在数组中的位置，即第 i 个数据包的 ID 为（从 1 开始计数，非数组下标 0）；
        如果某个数据包右侧没有满足条件的数据包，则输出 0。
        */
    public static int[] solve(int[][] packets) {
        int n = packets.length;
        int[] res = new int[n]; // 存当前右边合法答案的下标 最后记得+1
        Arrays.fill(res, -1); // 默认找不到合法答案
        
        // 每个权重一个栈，栈内下标对应的优先级从栈底到栈顶递减，栈顶离当前最近
        // key - weight
        // value - 同weight下 [[priority,idx]]
        Map<Integer, Deque<Integer>> map = new HashMap<>();
        
        // 遍历package 倒序遍历 保证栈顶是离当前数据包最近的
        for (int i = n - 1; i >= 0; i--) {
            // 当前数据包
            int priority = packets[i][0];
            int weight = packets[i][1];
            
            Deque<Integer> stack = map.get(weight);
            if (stack == null || stack.isEmpty()) {
                stack = new ArrayDeque<>();
                map.put(weight, stack);
            }
            
            while (!stack.isEmpty() && packets[stack.peek()][0] <= priority) {
                stack.pop();
            }
            
            // 存答案
            if (stack.isEmpty()) {
                res[i] = 0;
            } else {
                res[i] = stack.peek() + 1;
            }
            
            // 存下标
            stack.push(i);
        }
        
        System.out.println("map:" + map);
        return res;
    }
    
    static void main() {
        int[][] packets = {{3, 1}, {3, 1}, {8, 2}, {4, 2}, {5, 1}, {1, 3}, {8, 2}, {2, 1}, {7, 4}, {9, 2}, {6, 1}, {9, 3}};
        // [5, 5, 10, 7, 11, 12, 10, 11, 0, 0, 0, 0]
        System.out.println(Arrays.toString(solve(packets)));
        
        // int[][] arr = {{5, 10}, {6, 10}, {4, 10}};
        // // [2,0,0]
        // System.out.println(Arrays.toString(solve(arr)));
        //
        // int[][] arr1 = {{5, 10}, {7, 22}};
        // // [0,0]
        // System.out.println(Arrays.toString(solve(arr1)));
    }
}
