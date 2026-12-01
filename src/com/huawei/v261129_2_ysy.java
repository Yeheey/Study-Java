package com.huawei;

import java.util.*;

public class v261129_2_ysy {
    /*
        【矿区储量分析】--【网格BFS】
        题目描述
        给定一个 M × N 的二维网格，每个网格表示一个矿区位置的储量。若储量为 0，表示该位置无矿区。若储量为正整数，表示该位置有矿区且储量为该数值。
        矿区由相邻（上下左右四个方向）的储量非零网格组成连通区域。一个矿区的总储量等于该连通区域内所有网格的储量之和。
        请找出所有矿区的总储量，将其按升序排序后，返回第 K 小的矿区总储量。若矿区总数小于 K，则返回 -1。
        
        输入描述
        K 为整数，表示要查找第几小的矿区总储量，1 ≤ K ≤ 100。
        mine_reserves 为二维数组，表示矿区网格。网格行数和列数均不超过 200，每个格子的值为 0 至 200 的非负整数。用例保证输入格式正确。
        
        输出描述
        返回排序后第 K 小的储量值。矿区总数小于 K 时返回 -1。
    */
    static int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    static List<Integer> res;
    static boolean[][] visited;
    static int curSum; // 当前矿区的总量
    
    public static void bfs(int i, int j, int[][] matrix, int r, int c, Queue<int[]> q) {
        if (i >= r || i < 0 || j >= c || j < 0 || visited[i][j] || matrix[i][j] == 0) {
            return;
        }
        
        visited[i][j] = true;
        curSum += matrix[i][j];
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            for (int[] dir : directions) {
                int newI = x + dir[0];
                int newJ = y + dir[1];
                if (newI >= r || newI < 0 || newJ >= c || newJ < 0 || visited[newI][newJ] || matrix[newI][newJ] == 0) {
                    continue;
                }
                visited[newI][newJ] = true;
                curSum += matrix[newI][newJ];
                q.add(new int[]{newI, newJ});
            }
            
        }
        
        
    }
    
    public static int solve(int k, int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return -1;
        }
        int r = matrix.length;
        int c = matrix[0].length;
        res = new ArrayList<>(); // 存每个矿区的总储量
        visited = new boolean[r][c];
        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (!visited[i][j] && matrix[i][j] != 0) {
                    // 存下标
                    Queue<int[]> q = new ArrayDeque<>();
                    q.add(new int[]{i, j});
                    curSum = 0;
                    bfs(i, j, matrix, r, c, q);
                    res.add(curSum);
                }
            }
        }
        
        
        Collections.sort(res);
        
        return (res.isEmpty() || k > res.size()) ? -1 : res.get(k - 1);
    }
    
    static void main() {
        int k1 = 2;
        int[][] mine_reserves1 = {{1, 2, 0, 0, 0}, {3, 1, 0, 0, 0}, {0, 0, 5, 0, 0}, {0, 0, 0, 2, 3}};
        // 5
        System.out.println(solve(k1, mine_reserves1));
        
        int k2 = 1;
        int[][] mine_reserves2 = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};
        // -1
        System.out.println(solve(k2, mine_reserves2));
    }
}
