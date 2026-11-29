package com.huawei;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class c27_ysy_1 {
    /*
        【27.小明减肥】--【动态规划+DFS+回溯】--【零钱问题】
        题目描述
        小明有n个可选运动，每个运动有对应卡路里，想选出其中k个运动且卡路里和为t。
        k，t，n都是给定的。求出可行解数量
        
        输入描述
        第一行输入 n t k
        第一行输入 每个运动的卡路里 按照空格进行分割
        
        备注：0 < n < 10，t > 0, 0 < k <= n
        每个运动量的卡路里 > 0
        输出描述：求出可行解数量
    */
    
    static List<List<Integer>> res = new ArrayList<>(); // 可行解存结果中 res=temp.size()
    static List<Integer> path = new ArrayList<>(); // 当前选中方案
    
    /**
     * idx - 当前选中的calorie下标
     * n - 一共运动数量
     * t - 需要选中的卡路里总和
     * k - 需要选中的运动个数
     * path - 当前可行解
     * sum - 当前选中的运动卡路里总和
     */
    static void dfs(int idx, int n, int t, int k, int[] calorie, List<Integer> path, int sum) {
        // 当前卡路里值已经超过总和 退出
        if (sum + calorie[idx] > t) {
            return;
        }
        
        // 收集答案
        if (sum + calorie[idx] == t && path.size() == k - 1) {
            List<Integer> temp = new ArrayList<>(path);
            temp.add(calorie[idx]);
            res.add(new ArrayList<>(temp));
            return;
        }
        
        // 加入当前结果
        int cur = calorie[idx]; // 当前选中的卡路里
        path.add(cur);
        sum += cur;
        
        // 从idx+1 开始遍历 不重复选中
        for (int i = idx + 1; i < n; i++) {
            // 递归下一个
            dfs(i, n, t, k, calorie, path, sum);
        }
        
        // 回溯
        path.removeLast();
        sum -= cur;
    }
    
    public static int solve(int n, int t, int k, int[] calorie) {
        path = new ArrayList<>();
        Arrays.sort(calorie);
        
        for (int i = 0; i < calorie.length; i++) {
            dfs(i, n, t, k, calorie, path, 0);
        }
        
        System.out.println("res" + res);
        return res.size();
    }
    
    static void main() {
        int n = 4; // 可选运动
        int t = 3; // 卡路里和
        int k = 2; // 目标选中
        int[] calorie = {1, 1, 2, 3};
        System.out.println(solve(n, t, k, calorie));
    }
}
