package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261108_3_ai_answer {
    /*
        【26.11.18-3】【订单配送路径规划】--【动态规划+DFS】--74min+6min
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
    static boolean[] visited;
    static List<List<Integer>> path; // 选择订单的路径
    static int curTotal; // 总花费时间or距离
    static int res; // 最后值
    static int n; // 订单数量
    
    public static void dfs(int idx, int[][] orders) {
        // 如果已经访问过 或者 当前的时间落不到 所在区间内
        if (visited[idx]) {
            return;
        }
        
        int[] order = orders[idx]; // 当前订单
        int[] point = {order[0], order[1]}; // 当前坐标
        int[] prePoint = new int[2]; // 获取path路径最后一个坐标 没有就是 [0,0]
        if (!path.isEmpty()) {
            prePoint[0] = path.get(path.size() - 1).get(0);
            prePoint[1] = path.get(path.size() - 1).get(1);
        }
        // 计算path 后两位坐标的距离 如果path.size == 1 从（0,0）算
        int distance = Math.abs(prePoint[0] - point[0]) + Math.abs(prePoint[1] - point[1]);
        // 如果当前total+现在距离 不在范围内
        if (curTotal + distance < orders[idx][2] || curTotal + distance > orders[idx][3]) {
            return;
        }
        
        // 加入当前订单
        visited[idx] = true;
        List<Integer> tmp = new ArrayList<>();
        tmp.add(point[0]);
        tmp.add(point[1]);
        path.add(new ArrayList<>(tmp));
        curTotal += distance;
        // 收集答案
        if (path.size() == n) {
            int x = path.get(path.size() - 1).get(0);
            int y = path.get(path.size() - 1).get(1);
            res = Math.min(res, curTotal + Math.abs(x) + Math.abs(y));
        }
        
        // 重头继续递归
        for (int i = 0; i < orders.length; i++) {
            if (visited[i]) {
                continue;
            }
            dfs(i, orders);
        }
        
        // System.out.println("1---" + curTotal);
        // System.out.println(path);
        
        // 回溯
        visited[idx] = false;
        path.remove(path.size() - 1);
        curTotal -= distance;
    }
    
    public static int solve(int[][] orders, int capacity) {
        int totalWeight = 0;
        for (int[] order : orders) {
            int weight = order[4];
            totalWeight += weight;
        }
        if (totalWeight > capacity) {
            return -1;
        }
        
        // 背包不超过限制的情况下 dfs
        curTotal = 0;
        n = orders.length;
        path = new ArrayList<>(); // 存订单二维坐标
        visited = new boolean[n];
        res = Integer.MAX_VALUE;
        
        for (int i = 0; i < orders.length; i++) {
            dfs(i, orders);
        }
        
        return res == Integer.MAX_VALUE ? -1 : res;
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
