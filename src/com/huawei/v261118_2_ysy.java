package com.huawei;

import java.util.ArrayDeque;
import java.util.Deque;

public class v261118_2_ysy {
    /*
        【26.11.18】【提交性能异常定位】--【滑动窗口+单调队列】
        题目描述
        某公司维护着一个大型代码仓库，每天产生大量代码提交（commit），需要快速定位哪一次提交首次引入性能异常波动问题。
        能异常分析方式：从某个 commit 开始，观察连续 w 个性能分数（performanceScore），如果观察窗口内最大性能分数与最小性能分数差值超过阈值 threshold，则认为出现了性能异常。
        当前给定一组 commit 记录，请找到第一个性能异常的窗口，并返回该窗口的起始 commit id，若不存在返回 -1。
            “连续 w 个”指提交列表中连续的 w 条记录，不要求 commit id 的数值连续。第一个窗口指按列表顺序起始位置最靠前的完整窗口，差值必须严格大于阈值才视为异常。
        
        输入描述
        输入包含以下参数：
        ids：commit 列表，一维数组，数组成员 commit id 为正整数，递增排列但不保证连续。
        scores：performanceScore 列表，一维数组，数组成员表示与 commit 列表下标一一对应的性能分数。
        windowSize：正整数，即正文中的 w，表示窗口区间大小。
        threshold：非负整数，表示性能阈值。
        
        输出描述
        返回第一个性能异常窗口的起始 commit id；若不存在则返回 -1。
        
        数据范围：
        设提交列表长度为 n，2 <= n <= 10^5。
        ids 与 scores 长度相同，均为 n。
            1 <= ids[i] <= 2147483647，且 ids 严格递增。
            0 <= scores[i] <= 10^6。
            1 <= windowSize <= n。
            0 <= threshold <= 10^6。
          */
    
    /**
     * ids 提交id
     * scores 性能分数
     * windowSize 窗口大小
     * threshold 阈值
     */
    public static long solve(long[] ids, int[] scores, int windowSize, int threshold) {
        int n = scores.length;
        // 存下标 单调不增，队首最大
        Deque<Integer> maxQ = new ArrayDeque<>();
        // 存下标 单调不减，队首最小
        Deque<Integer> minQ = new ArrayDeque<>();
        
        for (int right = 0; right < n; right++) {
            // 1.右边界扩张 新增入队
            while (!maxQ.isEmpty() && scores[maxQ.peekLast()] <= scores[right]) {
                maxQ.pollLast(); // 弹出最后一个比当前值还小的下标
            }
            maxQ.offer(right);
            
            while (!minQ.isEmpty() && scores[minQ.peekLast()] >= scores[right]) {
                minQ.pollLast(); // 弹出最后一个比当前值还大的下标
            }
            minQ.offer(right);
            
            // 2.左边界 不合法时 不操作
            int left = right - windowSize + 1;
            if (left < 0) {
                continue;
            }
            
            // 左边界 减少入队
            while (!maxQ.isEmpty() && maxQ.peekFirst() < left) {
                maxQ.pollFirst();
            }
            while (!minQ.isEmpty() && minQ.peekFirst() < left) {
                minQ.pollFirst();
            }
            
            // 窗口已形成
            if (!maxQ.isEmpty() && !minQ.isEmpty()) {
                int span = scores[maxQ.peekFirst()] - scores[minQ.peekFirst()];
                if (span > threshold) {
                    return ids[left];
                }
            }
        }
        
        return -1;
        
    }
    
    static void main() {
        long[] ids = {100, 101, 102, 103, 104, 105};
        int[] scores = {95, 96, 97, 70, 40, 10};
        int windowSize = 3;
        int threshold = 20;
        // 101
        System.out.println(solve(ids, scores, windowSize, threshold));
        
        long[] ids1 = {1, 2, 3, 4, 5};
        int[] scores1 = {100, 98, 97, 96, 50};
        int windowSize1 = 2;
        int threshold1 = 30;
        // 4
        System.out.println(solve(ids1, scores1, windowSize1, threshold1));
        
        long[] ids2 = {1, 2, 3};
        int[] scores2 = {100, 50, 10};
        int windowSize2 = 1;
        int threshold2 = 1;
        // -1
        System.out.println(solve(ids2, scores2, windowSize2, threshold2));
    }
}
