package com.huawei;

public class v260812_3_ysy {
    /*
    【26.8.12-3】末世分配资源包--【二分答案+验证check(mid)】--三刷35min（还是有点分不清边界）
    题目描述
    末世时代，政府为各地分配资源，现有资源分配表 nums[n]，要求按如下规则分配给 k 个营地：
        1.每个营地只分配一段连续的分配表
        2.每个营地至少分到一份资源
        3.所有的资源必须全部分出
        4.分配方式：尽量平均分配（即：得利最大的营地获得的资源值尽量小）

    输入描述
    资源存储数组 nums[n]（资源数 n: 0≤n≤1000，每份资源数：1≤nums[i]≤100000）
    营地数 k（1≤k≤min(50,n)）

    输出描述
    在最优平均分配情况下，得利最大团队所获得的资源数
    */
    
    /**
     * nums[n]资源数
     * k 营地数
     * */
    static int solve(int[] nums, int k) {
        int min = 0; // 只分配1个 下限是资源包的最大值
        int max = 0; // 全部给1个营队 上限
        
        for (final int num : nums) {
            if (num > min) {
                min = num;
            }
            max += num;
        }
        
        // 缩小边界 猜mid是否是最后值
        while (min < max) {
            int mid = (max - min) / 2 + min;
            
            int seg = 1; // 按照当前mid分 可以分给几个营地
            int curSum = 0; // 当前段内总和
            for (final int num : nums) {
                if (curSum + num > mid) {
                    // 重开一个新段
                    seg++;
                    // 重置当前段内和 加上当前的
                    curSum = num;
                } else {
                    // 没超过 继续加当前和
                    curSum += num;
                }
            }
            
            // 判断当前seg与k的关系
            if (seg <= k) {
                // 说明mid找大了 按照mid分完 还不到k个营地
                max = mid;
            } else {
                min = mid + 1;
            }
        }
        
        return max;
    }
    
    static void main() {
        int[] nums = {3, 4, 2, 1};
        int k = 4;
        // 4
        System.out.println(solve(nums, k));
        
        int[] nums1 = {4, 3, 6, 9, 7};
        int k1 = 2;
        // 16
        System.out.println(solve(nums1, k1));
    }
}
