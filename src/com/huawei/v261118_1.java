package com.huawei;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class v261118_1 {
    /*
        【26.11.18-1】【Token消耗排行榜】--【模拟计算+排序】--10min
        题目描述
        某科技公司为全体员工配备了 AI 编程助手，系统会自动记录员工每次使用消耗的 token 数量。每条消耗记录包含两个字段：员工工号和本次消耗的 token 数量。
        请你根据消耗记录，统计每位员工的 token 总消耗量，并返回总消耗量最高的 K 名员工的工号。
        
        输入描述
        输入包含以下参数：
        records：记录列表，其中每条记录为 [empId, tokens]，分别表示员工工号和 token 消耗数量。
        k：整数，表示需要返回的员工人数。
        
        输出描述
        返回消耗量排名前 K 的员工工号列表，按总消耗量从高到低排列；若多名员工的总消耗量相同，则按工号从小到大排列。
        如果 K 大于员工总数，返回所有员工，仍按上述规则排列。
        数据范围：
            1 <= records.length <= 10^5。
            1 <= empId <= 10^5。
            1 <= tokens <= 10^4。
            1 <= k <= 10^5。
    */
    
    static List<Integer> solve(int[][] records, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (final int[] record : records) {
            int number = record[0];
            int tokens = record[1];
            map.merge(number, tokens, Integer::sum);
        }
        List<List<Integer>> sorted = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int val = entry.getValue();
            List<Integer> tmp = new ArrayList<>();
            tmp.add(key);
            tmp.add(val);
            sorted.add(tmp);
        }
        
        sorted.sort((a, b) -> {
            return b.get(1).equals(a.get(1)) ? a.get(0) - b.get(0) : b.get(1) - a.get(1);
        });
        // System.out.println(sorted);
        
        List<Integer> res = new ArrayList<>();
        int n = sorted.size();
        for (int i = 0; i < Math.min(k, n); i++) {
            res.add(sorted.get(i).get(0));
        }
        return res;
    }
    
    static void main() {
        int[][] records1 = {{1, 100}, {2, 200}, {1, 50}, {3, 150}, {2, 100}};
        int k1 = 2;
        // [2,1]
        System.out.println(solve(records1, k1));
        
        int[][] records2 = {{3, 10}, {1, 20}, {3, 10}, {2, 5}};
        int k2 = 5;
        // [1,3,2]
        System.out.println(solve(records2, k2));
    }
}
