package com.huawei;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class v260909_2_ysy_extension_1 {
    /*
     【26.9.9-2】图的遍历--邻接表BFS
     题目描述
     给定一个无向图，顶点编号从 1 到 n；从顶点 1 出发，进行层序优先搜索(BFS)
     当某个顶点有多个邻接点时，按照编号从小到大的顺序依次访问，输出遍历过程中访问顶点的顺序。
     1≤n≤100，0≤m≤100。
     若不连通，DFS 从顶点 1 出发无法遍历所有顶点，输出只包含可达顶点。输入保证没有自环如 (i,i)，即顶点到自身的边；
     同时输入保证不会有多条相同的边，如 (1,2) 出现两次。

     输入描述
     整数 n, m：表示顶点数和边数；
     二维数组 graph：每个元素有两个整数 u, v，表示 u 和 v 之间有一条无向边；
     输出描述
     数组：数组元素表示层序优先搜索(BFS)访问顶点的顺序（从 1 开始）；
     */
    
    static boolean[] visited;
    static List<List<Integer>> edges; // 邻接表
    
    /**
     * n是顶点数
     * m是边数
     * graph邻接关系
     */
    static List<Integer> solve(int n, int m, int[][] graph) {
        // 初始化
        visited = new boolean[n + 1]; // 索引0 无用 只占位置
        edges = new ArrayList<>();
        
        // 邻接表 0-n 0只占位
        for (int i = 0; i < n + 1; i++) {
            edges.add(new ArrayList<>());
        }
        
        for (int i = 0; i < m; i++) {
            int u = graph[i][0];
            int v = graph[i][1];
            edges.get(u).add(v);
            edges.get(v).add(u);
        }
        
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(1); // 从顶点1开始遍历
        visited[1] = true;
        
        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.poll(); // 出队
            res.add(node);
            
            List<Integer> tmp = edges.get(node); // 当前cur连接的所有点
            for (int cur : tmp) {
                if (!visited[cur]) {
                    q.offer(cur);
                    visited[cur] = true;
                }
            }
            
        }
        
        return res;
    }
    
    public static void main(String[] args) {
        int n = 9;
        int m = 8;
        int[][] graph = {{3, 6}, {2, 3}, {2, 4}, {2, 5}, {4, 7}, {5, 8}, {5, 9}, {1, 2}};
        // 预期输出：[1,2,3,4,5,6,7,8,9]
        System.out.print("ans：" + solve(n, m, graph));
    }
}
