package com.huawei;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class v260923_2 {
    /*
        【小菊的寻宝之旅】--【BFS+邻接表】--二刷20min--不太熟
        题目描述
        小菊听说在一个神秘的城堡里藏着宝藏，她决定去寻宝。城堡由 n 个房间组成，某些房间之间有通道相连。小菊从房间 s 出发，想要到达藏有宝藏的房间 t。
        给定房间数量 n、通道列表 edges、起点 s 和终点 t，求小菊从起点到终点经过通道最短的路径长度。所有通道长度相同且均为 1，例如房间 1 → 2 → 3 经过两条通道，路径长度为 2。
        如果起点和终点相同，返回 0；如果终点无法到达，返回 -1。
        
        输入描述
        第一行输入房间数量 n，满足 1 ≤ n ≤ 10000，房间编号为 1 到 n。
        第二行输入二维数组 edges，表示无向通道列表。边数 m 满足 0 ≤ m ≤ 100000，允许自环和重边。
        第三行输入起点 s，第四行输入终点 t，满足 1 ≤ s,t ≤ n。
        
        输出描述
        输出从起点 s 到终点 t 的最短路径长度。若 s=t 则输出 0；若终点不可达则输出 -1。
    */
    
    static boolean[] visited;
    
    public static int solve(int n, int[][] edges, int s, int t) {
        if (edges == null || edges.length == 0) {
            return 0;
        }
        
        // 1-n
        List<List<Integer>> graph = new ArrayList<>(); // 邻接表
        for (int i = 0; i < n + 1; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (final int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            // ✅️自环不用再加
            if (u == v) {
                continue;
            }
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        
        visited = new boolean[n + 1];
        Queue<Integer> q = new ArrayDeque<>();
        // 从起点房间开始
        q.offer(s);
        visited[s] = true;
        int step = 0; // 当前循环步数
        
        while (!q.isEmpty()) {
            int size = q.size(); // 当前层的节点的个数
            step++; // ✅️每次查找 step+1
            
            for (int i = 0; i < size; i++) {
                int top = q.poll(); // 弹出队首
                List<Integer> levels = graph.get(top); // 与top相关的房间号
                
                for (int cur : levels) {
                    if (visited[cur]) {
                        continue;
                    }
                    // ✅️先遇到的 一定是最短路径 直接返回
                    if (cur == t) {
                        return step;
                    }
                    q.offer(cur);
                    visited[cur] = true;
                }
            }
        }
        
        return !visited[t] ? -1 : step;
    }
    
    static void main() {
        int n = 4;
        int[][] edges = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        int s = 1;
        int t = 4;
        // 2  1-3-4
        System.out.println(solve(n, edges, s, t));
        
        int n1 = 4;
        int[][] edges1 = {{1, 2}, {2, 1}, {3, 4}, {4, 3}};
        int s1 = 1;
        int t1 = 3;
        // -1
        System.out.println(solve(n1, edges1, s1, t1));
        
        int n2 = 4;
        int[][] edges2 = {{1, 1}, {1, 2}, {2, 3}, {3, 4}};
        int s2 = 1;
        int t2 = 4;
        // 3 1→4
        System.out.println(solve(n2, edges2, s2, t2));
        
        int n3 = 5;
        int[][] edges3 = {};
        int s3 = 1;
        int t3 = 1;
        // 0
        System.out.println(solve(n3, edges3, s3, t3));
        
        int n5 = 6;
        int[][] edges5 = {{1, 2}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {1, 6}, {2, 5}};
        int s5 = 1;
        int t5 = 6;
        // 期望输出：1（直接1-6）
        System.out.println(solve(n5, edges5, s5, t5));
    }
}
