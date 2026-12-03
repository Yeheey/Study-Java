package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261125_1 {
    /*
    【26.11.25-1】【账户流水查询】--【前缀和+二分查找】--20min
    题目描述
    小明有一个银行账户，他按时间顺序进行了一系列操作。操作有两种：
        - 存入：往账户里存入一笔钱。
        - 查询：给定一个金额 x，问从开户到现在，最早在哪一次操作之后，账户余额首次达到或超过 x；如果当前余额始终没有达到 x，输出 -1。
    注意：账户只有存入，没有取出。
    
    输入描述
    输入包括一个整数 n 与一个二维数组 ops：
        - 整数 n：表示操作次数，1 ≤ n ≤ 10^5；
        - 二维数组 ops：格式为 [[1, a], [2, x], …]，1 表示存入，2 表示查询；
        [1, a] 表示存入 a 元 (1 ≤ a ≤ 10^9)，
        [2, x] 表示查询余额首次达到或超过 x 时的操作编号 (1 ≤ x ≤ 10^18)。
    
    输出描述
    对输入数组 ops 中的每个查询操作，输出一个整数，表示满足条件的最早操作编号（数组下标从 1 开始，包括存入和查询操作）；如果不存在，输出 -1。
    如果输入没有查询操作，返回空数组 []。
    */
    
    // 二分查找 找到第一个比val值大的下标 没有返回-1
    static int toBinSearch(List<Long> preSum, long val) {
        int right = preSum.size() - 1;
        // 当要找的值比最大值还要大 是找不到的 返回-1
        if (preSum.get(right) < val) {
            return -1;
        }
        // 前缀和 0是占位 从1开始找
        int left = 1;
        while (left < right) {
            int mid = (right - left) / 2 + left;
            
            if (val <= preSum.get(mid)) {
                // 要找的下标在左边 缩右边界
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
    
    public static List<Integer> solve(int n, int[][] ops) {
        List<Long> preSum = new ArrayList<>();// 0 只占位
        List<Integer> res = new ArrayList<>();
        preSum.add(0L);
        long sum = 0;
        
        for (int i = 0; i < n; i++) {
            int oper = ops[i][0]; // 1存2查
            long val = ops[i][1];
            
            if (oper == 1) {
                sum += val;
                preSum.add(sum);
            } else if (oper == 2) {
                // ✅️为降低复杂度-二分查找
                // 存前一个的余额
                preSum.add(sum);
                res.add(toBinSearch(preSum, val));
            }
        }
        
        // System.out.println("preSum" + preSum);
        
        return res;
    }
    
    static void main() {
        int n = 5;
        int[][] ops = {{1, 3}, {1, 7}, {2, 5}, {2, 8}, {2, 20}};
        // [2,2,-1]
        System.out.println(solve(n, ops));
        
        int n1 = 4;
        int[][] ops1 = {{1, 100}, {2, 50}, {1, 1}, {2, 101}};
        // [1,3]
        System.out.println(solve(n1, ops1));
        
        int n2 = 3;
        int[][] ops2 = {{1, 1500000000}, {1, 1500000000}, {2, 2000000000}};
        // [2]
        System.out.println(solve(n2, ops2));
    }
}
