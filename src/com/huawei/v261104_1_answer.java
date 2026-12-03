package com.huawei;

import java.util.HashSet;
import java.util.Set;

public class v261104_1_answer {
    /*
        【26.11.4-1】【汽车出行路线重复检测】--【滑动窗口】
        题目描述
        汽车智能导航系统按行驶顺序记录车辆经过的地点编号，得到数组locations。请统计其中的闭环路线条数。
        一条闭环路线是起止下标分别为i和j的连续子路线，满足0≤i<j<n，且两端都计入路线。它同时满足以下条件。
            1.起点与终点的地点编号相同。
            2.中间的地点编号两两不同。
            3.中间各地点的编号均不同于起点编号。
        中间段可以为空，因此两个相邻的相同地点也构成闭环。按起止下标计数，地点编号序列相同但下标区间不同的闭环分别计入结果。不同闭环可以重叠。
        
        输入描述
        输入一行，内容为方括号包围的非负整数数组，元素用英文逗号分隔。括号和逗号旁允许有额外空白。空数组写作0。
        数组长度n满足0≤n≤10。每个地点编号满足0≤locations[i]≤10。
        
        输出描述
        输出一行一个十进制整数，表示闭环路线的条数。没有闭环时输出0。
    */
    
    public static int solve(int[] locations) {
        Set<Integer> active = new HashSet<>();
        int left = 0;
        int answer = 0;
        for (int location : locations) {
            // 插入成功表示地点不在当前无重复窗口内。
            if (active.add(location)) {
                continue;
            }
            answer++;
            // 越过旧起点，集合中的该地点由本次出现代表。
            while (locations[left] != location) {
                active.remove(locations[left++]);
            }
            left++;
        }
        return answer;
    }
    
    static void main() {
        int[] input1 = {1, 2, 1, 3, 4};
        // 1
        System.out.println(solve(input1));
        
        int[] input2 = {2, 5, 3, 2, 4, 6, 4};
        // 2
        System.out.println(solve(input2));
        
        int[] input3 = {1, 1, 1};
        // 2
        System.out.println(solve(input3));
        
        int[] input4 = {1, 2, 3, 4};
        // 0
        System.out.println(solve(input4));
        
        int[] input5 = {1, 2, 2, 1};
        // 1
        System.out.println(solve(input5));
        
        int[] input6 = {1, 2, 1, 2, 1};
        // 3
        System.out.println(solve(input6));
    }
}
