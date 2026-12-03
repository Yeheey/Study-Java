package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261108_1 {
/*
    【26.11.08-3】【寻找服务器组的最小差值下标】--【前缀和】--50min--【分界点本身不计入任一集群 读题错误】
    时间限制：1 秒　空间限制：262MB
    题目描述
    某数据中心有 N 台服务器按编号顺序排列，第 i 台服务器当前承载的负载数为 nums[i]。运维系统需要选择一台服务器作为分界点，
    将其左侧的所有服务器划归为 A 集群，右侧的所有服务器划归为 B 集群（分界点本身不计入任一集群），使得两个集群的负载总量差值绝对值最小，从而实现负载均衡。
    若分界点选在最左端，A 集群负载视为 0；选在最右端，B 集群负载视为 0。 若存在多个负载差值最小的分界点，返回最左侧的服务器编号。
    
    输入
    整数数组 nums，nums[i] 表示第 i 台服务器的负载数，格式如 [1,7,3,6,5,6]。
    
    输出
    一个整数，表示选为分界点的服务器下标（从 0 开始）。
    
    数据范围:
        1 <= nums.length <= 10^4
        -1000 <= nums[i] <= 1000
*/
    
    public static int solve(int[] nums) {
        List<Integer> preSum = new ArrayList<>();
        int sum = 0;
        for (final int num : nums) {
            sum += num;
            preSum.add(sum);
        }
        System.out.println(preSum);
        if (nums.length == 1) {
            return 0;
        }
        
        int min = Integer.MAX_VALUE;
        int res = 0;
        // 分界点本身不计入任一集群
        for (int i = 0; i < nums.length; i++) {
            int leftSum = i == 0 ? 0 : preSum.get(i - 1);
            int rightSum = (i == nums.length - 1) ? 0 : preSum.getLast() - preSum.get(i);
            int c = Math.abs(leftSum - rightSum);
            if (c < min) {
                min = c;
                res = i;
            }
        }
        
        return res;
    }
    
    static void main() {
        int[] nums1 = {1, 7, 3, 6, 5, 6};
        System.out.println(solve(nums1)); // 3
        
        int[] nums2 = {1, 2, 3};
        System.out.println(solve(nums2)); // 1

        int[] nums3 = {2, 1, -1};
        System.out.println(solve(nums3)); // 0

        int[] nums4 = {5};
        System.out.println(solve(nums4)); // 0
    }
}
