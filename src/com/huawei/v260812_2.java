package com.huawei;

import java.util.*;

public class v260812_2 {
    /*
    【26.8.12-2】获取二叉树第k层的数值--【二叉树+BFS】--三刷26min
    题目描述
    给定一棵节点数为 n 的二叉树，树中每个节点均有一个节点编号和整型取值，节点编号取值 0 到 n−1，根节点所在层为第 0 层，其子节点为第 1 层，以此类推。
    已知节点取值以及节点父子关系，请返回第 k 层节点取值列表，按升序排列并去重。
    
    输入描述
    整数 n，表示节点数
    数组 vals，vals[i] 表示编号为 i 的节点取值
    二维数组 edges，edges 的子数组采用 [父节点编号, 子节点编号] 方式描述节点父子关系。
    例如：[[0,1],[0,2]] 中，[0,1] 表示节点 0 是节点 1 的父节点，同理 [0,2] 表示节点 0 是节点 2 的父节点整数 k，表示待返回取值列表的层
    其中 n 取值范围 1≤n≤1000，树的根节点固定编号为 0。节点值 −1000≤vals[i]≤1000。
    
    输出描述
    第 k 层节点的取值列表，升序排列并去除重复值。
    */
    // static boolean[] visited; // 是否访问过
    static List<List<Integer>> graph; // 邻接表
    
    /**
     * n-节点个数 1≤n≤1000  根节点是0 - 第0层
     * vals[i]-编号为i的节点值 −1000≤vals[i]≤1000
     * edges-[[父节点编号, 子节点编号],[...]]
     * k-返回第 k 层节点取值列表，按升序排列并去重
     * */
    static List<Integer> solve(int n, int[] vals, int[][] edges, int k) {
        Deque<Integer> q = new ArrayDeque<>(); // 队列存下标
        q.offer(0);
        int level = 0; // 当前为第0层
        
        List<Integer> levels = new ArrayList<>(); // 存目标层的节点编号
        
        while (!q.isEmpty()) {
            // 当前层的节点数
            int size = q.size();
            
            // 当前层就是目标层
            if (level == k) {
                levels.addAll(q);
                break;
            }
            
            // 根据父节点个数 BFS循环找其每一个子节点
            for (int i = 0; i < size; i++) {
                int cur = q.poll(); // 当前节点
                // 根据cur - 找其子节点
                for (int[] edge : edges) {
                    if (edge[0] == cur) {
                        q.offer(edge[1]); // 子节点入队
                    }
                }
            }
            
            level++; // 层数+1
        }
        
        HashSet<Integer> set = new HashSet<>(); // 去重
        for (int id : levels) {
            int c = vals[id];
            set.add(c);
        }
        List<Integer> res = new ArrayList<>(set);
        Collections.sort(res);
        
        return res;
    }
    
    static void main() {
        int n = 5;
        int[] vals = {5, 3, 8, 3, 7};
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}};
        int k = 2; // [3,7]
        // int k = 1; // [3,8]
        System.out.println("ans:" + solve(n, vals, edges, k));
        
        int n1 = 7;
        int[] vals1 = {10, 5, 8, 1, 6, 7, 9};
        int[][] edges1 = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        // int k1 = 1; // [5,8]
        int k1 = 2; // [1,6,7,9]
        System.out.println("ans:" + solve(n1, vals1, edges1, k1));
    }
}
