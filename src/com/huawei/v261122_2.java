package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261122_2 {
/*
    【26.11.22-2】【瓷器展览布展方案】--【动态规划+DFS】
    题目描述
    博物馆正在举办一场瓷器展览，有n件瓷器需要在一条直线展台上依次摆放。每件瓷器有一个观赏价值v[i]和一个易碎等级f[i] (1 ≤ f[i] ≤ 3)。
    为保护珍贵瓷器，布展规则如下：若相邻两件瓷器的易碎等级之差的绝对值大于1，则它们之间必须加装缓冲隔板，每块隔板成本为c。
    你可以选择跳过部分瓷器不展出，但至少需要展出一件瓷器，且一旦展出，必须按原始顺序排列。
    展览的总收益为所有展出瓷器的观赏价值之和，减去所需隔板的成本。求如何布展可以获得最大展览收益。
    
    输入描述
    输入依次为整数n、整数c、一维整数数组v、一维整数数组f，按样例在同一行用英文逗号分隔。
        - n：瓷器数量，2 ≤ n ≤ 500。
        - c：隔板成本，1 ≤ c ≤ 1000。
        - v[i]：每件瓷器的观赏价值，-1000 ≤ v[i] ≤ 10000。
        - f[i]：每件瓷器的易碎等级，1 ≤ f[i] ≤ 3。
    v和f的长度均为n，相同下标表示同一件瓷器。相邻关系是指所选展出序列中的相邻瓷器，而非必须在原数组中相邻。
*/
    
    static int maxProfit; // 输出的最大收益
    static boolean[] visited; // 是否展出瓷器 展出访问过置为true
    
    // n=500，\(2^{500}\) 是天文数字。
    // 哪怕你剪掉一部分，只要还在枚举子序列，n>20 就直接超时。
    // 剪枝只能适合 n 很小（n≤20）的版本，本题 n=500，DFS 路线本身选错
    static void dfs(int idx, int n, int c, int[] v, int[] f, int curValue, int curCost, List<Integer> path) {
        // 当前展品先加入展出
        visited[idx] = true;
        curValue += v[idx];
        boolean isFlag = false;
        if (!path.isEmpty()) {
            int preIdx = path.get(path.size() - 1); // 查看前一个加入的下标是什么
            if (Math.abs(f[idx] - f[preIdx]) > 1) {
                curCost += c; // 与前一个之间需要加上隔板
                isFlag = true; // 用于后续回溯
            }
        }
        path.add(idx);
        
        // 收集答案
        int curProfit = curValue - curCost;
        maxProfit = Math.max(maxProfit, curProfit);
        
        // 继续递归下一个
        for (int i = idx + 1; i < n; i++) {
            dfs(i, n, c, v, f, curValue, curCost, path);
        }
        
        // 回溯
        visited[idx] = false;
        curValue -= v[idx];
        if (isFlag) {
            curCost -= c;
        }
        path.remove(path.size() - 1);
    }
    
    // 输出：所有展出瓷器的观赏价值之和-所需隔板的成本
    public static int solve(int n, int c, int[] v, int[] f) {
        // 初始化
        maxProfit = Integer.MIN_VALUE;
        visited = new boolean[n];
        
        int curValue = 0; // 当前方案 利润总和
        int curCost = 0; // 当前方案 成本总和
        List<Integer> path = new ArrayList<>(); // 当前选中的瓷器 存下标
        
        for (int i = 0; i < n; i++) {
            dfs(i, n, c, v, f, curValue, curCost, path);
        }
        
        return maxProfit;
    }
    
    static void main() {
        System.out.println(solve(3, 5, new int[]{10, 20, 30}, new int[]{1, 2, 3})); // 60
        System.out.println(solve(3, 5, new int[]{10, 20, 30}, new int[]{1, 3, 2})); // 55
        System.out.println(solve(2, 3, new int[]{-5, 10}, new int[]{1, 3})); // 10
        System.out.println(solve(2, 2, new int[]{20, 20}, new int[]{1, 3})); // 38
        System.out.println(solve(2, 30, new int[]{20, 20}, new int[]{1, 3})); // 20
        System.out.println(solve(4, 4, new int[]{5, 8, 10, 7}, new int[]{1, 3, 2, 1})); // 26
        System.out.println(solve(3, 2, new int[]{-1, -2, -3}, new int[]{1, 2, 3})); // -1
    }
    
}
