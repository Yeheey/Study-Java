package com.huawei;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class v260729_1_ysy {
    /*
    【26.7.29-1】能量对撞--【模拟计算】--三刷20min
    题目描述
    在一个充满魔法能量的消除游戏中，一排排不同颜色的能量球（代表不同质量/能量值）静止在网格中。当玩家触发消除机制时，相邻的能量球会发生相互碰撞。
    
    消除规则：
    碰撞机制：当两个相邻的能量球相遇时，系统会根据它们的能量值（质量）进行判断。
    强弱判定：如果两个能量球的能量值不同，能量值较低的那个球会被对手的能量波吞噬，从而消除。
    同归于尽：如果两个能量球的能量值完全相同，它们会引发剧烈的能量湮灭反应，导致两者同时被消除。
    幸存条件：只有能量值足够高且未发生碰撞（或碰撞后存活）的能量球，才能留在场上继续等待下一轮消除。
    题目目标：
    给定一排初始的能量球序列，请模拟上述消除过程，找出最终留在场上的所有能量球及其顺序。
    
    约束：
    能量球的个数不超过 1000 个，能量球的能量值是非负整数，最大不超过 10000。
    
    输入描述
    输入共两行：
    第一行输入整数 n，表示能量球数量。
    第二行输入 n 个整数，使用英文逗号分隔，表示初始能量球序列。
    
    输出描述
    输出最终留在场上的所有能量球序列，以数组形式表示，格式为 [b1,b2,...,bm]。
    */
    
    /**
     * len - 能量球个数
     * energies - 能量值列表
     * */
    static List<Integer> solve(int len, int[] energies) {
        List<Integer> res = new ArrayList<>();
        
        if (len == 1) {
            res.add(energies[0]);
            return res;
        }
        
        int idx = 0;
        Queue<Integer> q = new ArrayDeque<>();
        
        while (idx < len) {
            int cur = energies[idx]; // 查看当前上场的能量球
            if (q.isEmpty()) {
                // 如果队列空  先存一个能量球
                q.offer(cur);
                if (idx == len - 1) {
                    res.add(cur);
                    return res;
                } else {
                    // 更新当前能量球为下一个
                    idx++;
                    cur = energies[idx];
                }
            }
            int top = q.peek(); // 查看队首 - 上一次存活的能量球
            if (top > cur) {
                // q队内不操作
            } else if (top == cur) {
                q.poll();
            } else {
                q.poll();
                q.offer(cur);
            }
            idx++;
        }
        
        res.addAll(q);
        
        return res;
    }
    
    static void main() {
        int n = 5;
        int[] nums = {3, 5, 5, 2, 3};
        // [3]
        System.out.println(solve(n, nums));
        
        int n1 = 5;
        int[] nums1 = {2, 3, 6, 2, 4};
        // [6]
        System.out.println(solve(n1, nums1));
    }
}



