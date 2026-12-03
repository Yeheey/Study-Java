package com.huawei;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class v261111_2 {
    /*
        【26.11.11-2】【工具慢调用均值】--【前缀和】--28min
        题目描述
        某个 AI Agent 服务允许智能体使用搜索、代码运行等多种工具来处理任务。每当一次调用结束，平台会保存该工具此次消耗的时间，计量单位为毫秒，以便观察运行效率。
        运维人员希望找出耗时较长的调用。每项询问会给出一个工具类别及数量，要求计算该工具最慢的若干次调用的平均耗时，从而分析效率瓶颈。
        现在提供 m 条调用记录和 z 项询问，请逐项给出所指定工具中耗时最大的 b 次记录的均值，结果向下舍入为整数。
        
        输入
        输入为一行，依次包含 m,z,records,asks，各项之间以逗号连接。
        m 为调用条数，z 为询问条数。二维列表 records 有 m 个元素，每项 [c,v] 表示工具类别 c 的一次调用耗时为 v 毫秒。
        二维列表 asks 含 z 项，每项 [c,b] 表示查询类别 c 中耗时最大的 b 次调用。具体列表写法见样例。
        
        输出
        输出长度为 z 的一维整数列表，元素按询问顺序排列，不含额外空格。
        如果某类别实际记录数量少于 b，使用该类别全部记录求均值；若该类别没有记录，则对应结果为 0。所有均值均向下取整。
        约束：1≤m,z≤10^5，1≤c≤10^5，0≤v≤10^9，1≤b≤10^9。记录的先后顺序任意，同一类别允许有多条记录，也允许询问没有出现过的类别。
        */
    
    /**
     * m-调用条数
     * z-询问条数
     * records-[[c,v]]-工具类别 c 的一次调用耗时为 v 毫秒  长度m
     * asks-[[c,b]]-查询类别 c 中耗时最大的 b 次调用  长度z
     * */
    public static long[] solve(int m, int z, int[][] records, int[][] asks) {
        // List<List<Integer>> list = new ArrayList<>();
        // key - c value - [v1,v2]
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            int name = records[i][0];
            int val = records[i][1];
            List<Integer> tmp = map.getOrDefault(name, new ArrayList<>());
            tmp.add(val);
            map.put(name, tmp);
        }
        
        // 前缀和map
        HashMap<Integer, List<Long>> prefixSum = new HashMap<>();
        map.forEach((k, v) -> {
            v.sort((a, b) -> {
                return b - a;
            });
            // System.out.println("k---" + k);
            // System.out.println("v---" + v);
            List<Long> t = caclPrefix(k, v);
            prefixSum.put(k, t);
        });
        
        // System.out.println("prefixSum" + prefixSum);
        long[] res = new long[z];
        for (int i = 0; i < z; i++) {
            int c = asks[i][0]; // 类别
            int b = asks[i][1]; // 取前b个
            long avg;
            if (prefixSum.get(c) == null) {
                avg = 0;
            } else {
                List<Long> preSum = prefixSum.get(c); // 前缀和
                if (b > preSum.size()) {
                    avg = preSum.getLast() / preSum.size();
                } else {
                    avg = preSum.get(b - 1) / b;
                }
            }
            res[i] = avg;
        }
        
        return res;
    }
    
    static List<Long> caclPrefix(int k, List<Integer> v) {
        List<Long> preSum = new ArrayList<>();
        long sum = 0;
        for (int i = 0; i < v.size(); i++) {
            sum += v.get(i);
            preSum.add(sum);
        }
        return preSum;
    }
    
    static void main() {
        int m = 6;
        int z = 4;
        int[][] records = {{4, 90}, {7, 60}, {4, 35}, {4, 130}, {7, 80}, {9, 12}};
        int[][] asks = {{4, 2}, {7, 5}, {8, 1}, {9, 1}};
        // [110,70,0,12]
        System.out.println(Arrays.toString(solve(m, z, records, asks)));
        
        int m1 = 3;
        int z1 = 2;
        int[][] records1 = {{6, 11}, {6, 26}, {6, 42}};
        int[][] asks1 = {{6, 2}, {6, 8}};
        // [34,26]
        System.out.println(Arrays.toString(solve(m1, z1, records1, asks1)));
        
    }
}
