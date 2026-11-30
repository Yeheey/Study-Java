package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v260909_2_ysy {
    /*
     【26.9.9-2】图的遍历--3刷27min【邻接表的DFS不熟悉】
     题目描述
     给定一个无向图，顶点编号从 1 到 n；从顶点 1 出发，进行深度优先搜索(DFS)
     当某个顶点有多个邻接点时，按照编号从小到大的顺序依次访问，输出遍历过程中访问顶点的顺序。
     1≤n≤100，0≤m≤100。
     若不连通，DFS 从顶点 1 出发无法遍历所有顶点，输出只包含可达顶点。输入保证没有自环如 (i,i)，即顶点到自身的边；
     同时输入保证不会有多条相同的边，如 (1,2) 出现两次。

     输入描述
     整数 n, m：表示顶点数和边数；
     二维数组 graph：每个元素有两个整数 u, v，表示 u 和 v 之间有一条无向边；
     输出描述
     数组：数组元素表示深度优先搜索访问顶点的顺序（从 1 开始）；
     */
    
    static boolean[] visited;
    static List<List<Integer>> edges; // 邻接表
    
    /**
     * node 是邻接表的下标 1-n
     * */
    static void dfs(int node, int n, List<Integer> res) {
        // node越界 或者 已经访问过
        if (node > n || visited[node]) {
            return;
        }
        
        // 节点node已经访问过
        res.add(node);
        visited[node] = true;
        
        // 获取当前node 连接的其他值
        List<Integer> edge = edges.get(node);
        for (int e : edge) {
            dfs(e, n, res);
        }
        
    }
    
    /**
     * n：顶点数
     * m：边数 graph.length
     * graph：无向边
     * */
    static List<Integer> solve(int n, int m, int[][] graph) {
        List<Integer> res = new ArrayList<>();
        // 初始化
        visited = new boolean[n + 1]; // 索引0 无用 只占位置
        edges = new ArrayList<>();
        
        // 索引是下标 1-n 值是编号连接点的集合
        for (int i = 0; i < n + 1; i++) {
            edges.add(new ArrayList<>());
        }
        
        for (int i = 0; i < m; i++) {
            int u = graph[i][0];
            int v = graph[i][1];
            // 双向加边
            edges.get(u).add(v);
            edges.get(v).add(u);
        }
        
        // 从edges的第1位开始遍历
        // [[], [2, 3], [1, 4], [1, 5, 6], [2], [3], [3]]
        dfs(1, n, res);
        return res;
    }
    
    public static void main(String[] args) {
        int n = 6;
        int m = 5;
        int[][] graph = {{1, 2}, {1, 3}, {2, 4}, {3, 5}, {3, 6}};
        // 预期输出：[1, 2, 4, 3, 5, 6]
        System.out.print(solve(n, m, graph));
    }
}
