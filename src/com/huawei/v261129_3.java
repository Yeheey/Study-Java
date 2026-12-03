package com.huawei;

import java.util.*;

public class v261129_3 {
/*
    【26.11.29-3】【最长连续消息子序列】--【单调队列】--42min （答案用的动态规划）
    题目描述
    网络中设备在通信时，会在消息中携带正整数编号（可能重复）作为发送序列。由于网络会出现拥堵和丢包的情况，设备收到消息的序号有可能是乱序的。
    
    假定消息发送序列 seqs 中存在满足如下规则的子序列：
        - 数值连续：子序列中数字为 k, k + 1, k + 2, …。
        - 索引递增：这些数字在原序列中出现的索引位置依次递增。
    当子序列长度大于或等于指定长度 threshold 时，认为当前的网络状况良好，否则网络情况较差。
    请对给定的消息序列和区间长度 threshold，判断当前网络情况是否良好，并输出连续的最长消息子序列。
    
    输入描述
    发送消息序列 seqs 为一维数组，数组长度不超过 1024，数组中的元素 m 满足 0 < m ≤ 1024。
    区间长度 threshold 为判定网络好坏的长度门限，1 ≤ threshold ≤ 1024。
    
    输出描述
    输出一维数组。
    第一个元素为 0 或 1   0 表示网络良好，1 表示网络情况较差。
    后续元素为满足上述条件的最长消息子序列。若有多个等长的最长消息子序列，只需输出最大元素值所在的序列。
    */
    
    public static List<Integer> solve(int[] seqs, int threshold) {
        // key-首次存的下标idx value-单调stack 存下标 [0,1,2]
        HashMap<Integer, Deque<Integer>> map = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < seqs.length; i++) {
            int cur = seqs[i];
            map.put(i, new ArrayDeque<>()); // 初始化 每一个索引都存一个空栈
            
            // 循环map 查看每一个栈顶 是否有 栈顶idx对应的值+1 == 当前值
            boolean isFlag = false; // 是否可以在已有的后缀继续加
            for (Map.Entry<Integer, Deque<Integer>> entry : map.entrySet()) {
                int key = entry.getKey();
                Deque<Integer> curStack = entry.getValue();
                int top = curStack.isEmpty() ? -1 : curStack.peekLast(); // 当前栈顶索引值
                if (top >= 0 && seqs[top] + 1 == cur) {
                    curStack.addLast(i);
                    map.put(key, curStack);
                    isFlag = true;
                }
            }
            if (!isFlag) {
                // 如果找不到 那就在当前索引栈里 压入第一个
                Deque<Integer> stack = map.get(i);
                stack.addLast(i);
                map.put(i, stack);
            }
        }
        
        // System.out.println("map" + map);
        
        int maxLen = Integer.MIN_VALUE;
        for (Map.Entry<Integer, Deque<Integer>> entry : map.entrySet()) {
            Deque<Integer> val = entry.getValue();
            if (val.size() > maxLen) {
                maxLen = val.size();
            }
        }
        
        List<Deque<Integer>> temp = new ArrayList<>(); // 暂存最大长度一样的数组
        for (Map.Entry<Integer, Deque<Integer>> entry : map.entrySet()) {
            Deque<Integer> val = entry.getValue();
            if (val.size() == maxLen) {
                temp.add(val);
            }
        }
        
        int network = maxLen >= threshold ? 0 : 1;// 网络状况
        res.add(network);
        
        
        if (temp.size() == 1) {
            for (final int j : temp.get(0)) {
                res.add(seqs[j]);
            }
        } else {
            // temp 多个最长子序列
            int max = Integer.MIN_VALUE; // 最大元素
            Deque<Integer> seq = new ArrayDeque<>(); // 最长子序列
            for (int i = 0; i < temp.size(); i++) {
                Deque<Integer> q = temp.get(i);
                int head = q.peekFirst();
                if (seqs[head] > max) {
                    max = seqs[head];
                    seq = new ArrayDeque<>(q);
                }
            }
            seq.forEach(item -> {
                res.add(seqs[item]);
            });
        }
        return res;
    }
    
    static void main() {
        int[] seqs = {100, 132, 101, 102, 103, 104, 105, 107, 109, 106, 108, 118, 119};
        int threshold = 5;
        // [0,100,101,102,103,104,105,106]
        System.out.println(solve(seqs, threshold));
        
        int[] seqs1 = {100, 101, 102, 103, 114, 115, 116, 117, 118, 104, 119, 120};
        int threshold1 = 5;
        // [0,114,115,116,117,118,119,120]
        System.out.println(solve(seqs1, threshold1));
        
        int[] seqs2 = {100, 101, 50, 51};
        int threshold2 = 3;
        // [1,100,101]
        System.out.println(solve(seqs2, threshold2));
    }
}
