package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261108_3 {
    /*
        【26.11.08-3】【订单配送路径规划】--【动态规划+DFS】--三刷45min
        题目描述
        在智能物流配送系统中，配送员需要按照最优路径完成多个订单的配送任务。
        给定多个订单信息，每个订单包含：位置坐标 (x, y)；时间窗口 [startTime, endTime]，必须在指定时间范围内完成配送；订单重量 weight。
        请根据如下约束条件，规划出一条能够完成所有订单配送的最优路径：
        
        起点与终点：配送员从起点 (0, 0) 出发，需访问所有订单位置，最后返回起点 (0, 0)；
        移动规则：每次只能移动到相邻位置（上下左右四个方向），移动一个单位距离消耗 1 个单位时间；
        载重限制：配送员有最大载重限制 capacity，出发时车辆装载所有订单货物，要求所有订单的总重量之和不超过 capacity；若总重量超过 capacity，则无法执行任务；
        时间窗口约束：每个订单必须在时间窗口 [startTime, endTime] 内完成配送，不允许提前到达后等待。即：配送员到达订单位置的时刻（即配送完成时刻）
        必须满足 startTime <= arrival_time <= endTime，若 arrival_time < startTime 或 arrival_time > endTime，均视为不满足约束。
       
        输入
        orders：二维数组，每个元素为 [x, y, startTime, endTime, weight]；
        capacity：整数，最大载重限制；
        
        输出
        返回一个整数，表示完成所有配送并返回起点所需的最短总时间；
        如果无法满足所有约束条件（包括载重超限或时间窗冲突），返回 -1。
        */
    static int n; // 订单数量
    static boolean[] visited; // 该订单是否访问过
    static List<List<Integer>> res; // 路径 存坐标
    static int curSum; // 当前花费时间
    static int minTime; // 最短时间
    
    /**
     * orders-[[x, y, startTime, endTime, weight],[...]]
     * capacity 最大载重限制
     * */
    public static int solve(int[][] orders, int capacity) {
        int totalWeight = 0;
        for (final int[] order : orders) {
            totalWeight += order[4];
        }
        if (totalWeight > capacity) {
            return -1;
        }
        
        n = orders.length;
        visited = new boolean[n]; // 订单是否访问过
        res = new ArrayList<>();
        curSum = 0;
        minTime = Integer.MAX_VALUE;
        
        for (int i = 0; i < orders.length; i++) {
            dfs(i, orders);
        }
        
        return minTime == Integer.MAX_VALUE ? -1 : minTime;
    }
    
    public static void dfs(int idx, int[][] orders) {
        // 递归出口 索引越界 or 已经访问过
        if (idx >= n || visited[idx]) {
            return;
        }
        
        // 上一个订单坐标
        int preX = res.isEmpty() ? 0 : res.getLast().get(0);
        int preY = res.isEmpty() ? 0 : res.getLast().get(1);
        // 当前坐标
        int pointX = orders[idx][0];
        int pointY = orders[idx][1];
        // 两个坐标距离
        int span = Math.abs(preX - pointX) + Math.abs(preY - pointY);
        // 当前时间
        int st = orders[idx][2];
        int et = orders[idx][3];
        
        // 提前预判 窗口时间冲突 return
        if (curSum + span < st || curSum + span > et) {
            return;
        }
        
        // 路径加入
        List<Integer> tmp = new ArrayList<>();
        tmp.add(pointX);
        tmp.add(pointY);
        res.add(new ArrayList<>(tmp));
        curSum += span;
        visited[idx] = true;
        
        // 提前收集答案 只要最后一个符合时间范围内 就可以直接return
        // ✅️当res存结束所有订单的时候 收集答案
        if (res.size() == n) {
            minTime = curSum + Math.abs(pointX) + Math.abs(pointY); // 当前总时间+返程
            return;
        }
        
        // 下一个订单 只要没被访问过 都要看一下
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, orders);
            }
        }
        
        // 回溯
        res.remove(res.size() - 1);
        curSum -= span;
        visited[idx] = false;
    }
    
    static void main() {
        int[][] orders = {{1, 2, 0, 5, 2}, {3, 1, 2, 8, 3}, {2, 3, 4, 10, 1}};
        int capacity = 5;
        // -1
        System.out.println("ans:" + solve(orders, capacity));
        
        int[][] orders1 = {{1, 1, 0, 10, 2}, {2, 2, 3, 15, 2}};
        int capacity1 = 4;
        // 8
        System.out.println("ans:" + solve(orders1, capacity1));
        
        int[][] orders2 = {{0, 0, 0, 5, 1}};
        int capacity2 = 10;
        // 0
        System.out.println("ans:" + solve(orders2, capacity2));
        
        int[][] orders3 = {{0, 2, 0, 10, 1}, {3, 0, 0, 3, 1}};
        int capacity3 = 10;
        // 10
        System.out.println("ans:" + solve(orders3, capacity3));
    }
}
