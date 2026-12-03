package com.huawei;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class v261104_3 {
/*
    【26.11.04-3】【相机对焦区域最优选择】--【模拟计算+矩阵前缀和】--70min
    题目描述
    相机自动对焦系统将画面划分为 m 行、n 列的区域，每个格子的对比度用一个整数表示，得到矩阵 contrastMatrix。
    请从矩阵中选取一个连续矩形区域，它必须完全位于矩阵内，且面积恰好等于 maxArea。矩形可以有不同的高度和宽度，只要两者的乘积满足面积要求。
    区域平均对比度等于区域内所有元素之和除以 maxArea。请计算所有合法矩形中的最大平均对比度，保留五位小数。
    
    输入描述
    输入只有一行，由一个二维整数数组和一个整数 maxArea 组成，中间以英文逗号分隔。例如下面的输入表示两行三列的矩阵，目标面积为二。
    [[1,2,3],[4,5,6]],2
    矩阵的行列数从数组结构中获得，每行的元素个数相同，分隔符和括号旁允许额外空白。
    数据范围为 1 ≤ m,n ≤ 350，0 ≤ contrastMatrix[i][j] ≤ 255，1 ≤ maxArea ≤ m×n。题目保证至少存在一种高度 h 和宽度 w，使 h×w=maxArea、h≤m 且 w≤n。
    
    输出描述
    输出一行最大平均对比度，固定保留五位小数。第六位小数按四舍五入处理，位数不足时补零。输出只包含数值和末尾换行符，例如 5.50000。
    */
    static int[][] prefix;
    
    // 分解maxArea可拆分的行和列
    static List<List<Integer>> format(int r, int c, int maxArea) {
        // maxArea = m*n m<=r && n<=c
        // 从1-maxArea 拆解因子 比如 6=2*3
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 1; i <= maxArea; i++) {
            int a = i;
            int mod = maxArea % i; // mod是a的余数
            if (mod != 0) {
                continue;
            }
            // 说明是因子 maxArea = a * b
            int b = maxArea / i;
            // 虽然是因子 但是超过所给矩阵的长和宽
            if (a > r || b > c) {
                continue;
            }
            List<Integer> temp = new ArrayList<>();
            temp.add(a);
            temp.add(b);
            res.add(temp);
        }
        return res;
    }
    
    // 计算对比度总和 【✅️重点会超时】
    static int countArea1(int i, int j, int w, int h, int[][] contrastMatrix) {
        int sum = 0;
        for (int x = i; x < i + w; x++) {
            for (int y = j; y < j + h; y++) {
                sum += contrastMatrix[x][y];
            }
        }
        return sum;
    }
    
    // ✅️改用前缀和
    static void build(int row, int col, int[][] contrastMatrix) {
        prefix = new int[row + 1][col + 1];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                prefix[i + 1][j + 1] = contrastMatrix[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];
            }
        }
        System.out.println("前缀和" + Arrays.deepToString(prefix));
    }
    
    static int countArea(int i, int j, int w, int h) {
        int r2 = i + w;
        int c2 = j + h;
        return prefix[r2][c2] - prefix[i][c2] - prefix[r2][j] + prefix[i][j];
    }
    
    public static String solve(int[][] contrastMatrix, int maxArea) {
        int row = contrastMatrix.length;
        int col = contrastMatrix[0].length;
        // 构建二维面积前缀和
        build(row, col, contrastMatrix);
        // 长×宽的可行解
        List<List<Integer>> list = new ArrayList<>(format(row, col, maxArea));
        System.out.println("list" + list);
        
        // 可行解对应的平均对比度
        double maxRes = 0.0;
        for (int k = 0; k < list.size(); k++) {
            int w = list.get(k).get(0);
            int h = list.get(k).get(1);
            
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    // 矩阵 i~i+w j~j+h
                    if (i + w > row || j + h > col) {
                        continue;
                    }
                    // 当前对比度总和
                    int curSum = countArea(i, j, w, h);
                    maxRes = Math.max(maxRes, (double) curSum / (w * h));
                }
            }
        }
        
        return String.format("%.5f", maxRes);
    }
    
    static void main() {
        int[][] contrastMatrix1 = {{1, 2, 3}, {4, 5, 6}};
        int maxArea1 = 2;
        // 5.50000
        System.out.println(solve(contrastMatrix1, maxArea1));
        
        int[][] contrastMatrix2 = {{10, 20}, {30, 40}};
        int maxArea2 = 1;
        // 40.00000
        System.out.println(solve(contrastMatrix2, maxArea2));
        
        int[][] contrastMatrix3 = {{1, 100, 100, 100}, {1, 1, 1, 1}};
        int maxArea3 = 4;
        // 75.25000
        System.out.println(solve(contrastMatrix3, maxArea3));
    }
}
