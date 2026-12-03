package com.huawei;

import java.util.Arrays;

public class v261118_3_answer {
    /*
        【26.11.18】【矩阵中最大的同元素矩形面积】--【枚举】
        题目描述
        给出一个 m × n 矩阵 (1 ≤ m, n ≤ 30)，矩阵中每个单元格的面积为 1，矩阵中的元素均为整数，请求出矩阵中同元素的最大矩阵面积。（不考虑有多个相同面积的情形）
        同元素矩形指由连续若干行、连续若干列构成，且其中所有元素都相同的子矩形，其边与原矩阵的行、列平行。
        
        输入描述
        二维数组 matrix，表示 m × n 的矩阵。数组内元素均为整数，0 ≤ matrix[i][j] ≤ 5000。
        矩阵满足 1 ≤ m, n ≤ 30，各行长度相同。输入按样例使用一行二维数组编码。
        
        输出描述
        返回一个整数，表示同元素的最大矩形面积。
        */
    public static int solve(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int best = 0;
        // 固定顶行并扩展底行，列一旦失效就保持失效。
        for (int top = 0; top < rows; top++) {
            boolean[] valid = new boolean[cols];
            Arrays.fill(valid, true);
            
            for (int bottom = top; bottom < rows; bottom++) {
                int width = 0;
                
                for (int c = 0; c < cols; c++) {
                    valid[c] &= matrix[bottom][c] == matrix[top][c];
                    if (!valid[c]) width = 0;
                    else {
                        width = c > 0 && matrix[top][c] == matrix[top][c - 1] ? width + 1 : 1;
                        best = Math.max(best, width * (bottom - top + 1));
                    }
                }
            }
        }
        return best;
    }
    
    static void main() {
        int[][] matrix = {{1, 3, 1, 0, 0}, {1, 4, 1, 1, 1}, {1, 5, 6, 7, 1}, {1, 0, 0, 1, 0}};
        // 4
        System.out.println(solve(matrix));
        
        int[][] matrix1 = {{1, 1, 1, 0, 0}, {1, 1, 1, 1, 1}, {1, 5, 6, 7, 1}, {1, 0, 0, 1, 0}};
        // 6
        System.out.println(solve(matrix1));
    }
}
