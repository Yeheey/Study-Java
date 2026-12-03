package com.huawei;

import java.util.HashMap;
import java.util.Map;

public class v261129_1 {
    /*
        【26.11.29-1】【最长稳定监控时段】--【滑动窗口+双指针】--37min
        题目描述
        某数据中心的核心服务器集群每秒上报一次运行状态。运维系统将连续 n 秒的上报记录压缩为一个长度为 n 的字符串 s，其中第 i 个字符表示第 i 秒时服务器的状态码（字符 A 至 F）。
        稳定时段定义为一段连续的监控区间，且区间内所有秒的状态码完全相同（即整段字符一致）。状态码存在误报，可以进行人工修正，
        把任意一秒的状态码改为任意其他状态码，但只允许至多 k 次人工修正。
        
        请计算在至多 k 次人工修正的前提下，能得到的最长稳定时段的长度。
        
        输入描述
        s 为长度为 n 的状态码字符串，按时间先后顺序排列，仅包含大写字母 A 至 F，1 ≤ n ≤ 10^5。
        k 为整数，表示允许的最大人工修正次数，0 ≤ k ≤ 10^5。
        
        输出描述
        输出一个整数，表示至多 k 次人工修正后能得到的最长稳定时段长度。
     */
    
    public static boolean isValid(HashMap<Character, Integer> map, int k) {
        // 除最高频次的字符外 剩余的次数总和<=k
        int otherSum = 0;
        char best = 0; // 最高频次的key值
        int high = Integer.MIN_VALUE; // 记录最高频次的val值
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            char key = entry.getKey();
            int val = entry.getValue();
            if (val > high) {
                high = val;
                best = key;
            }
        }
        
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            char key = entry.getKey();
            int val = entry.getValue();
            if (key != best) {
                otherSum += val;
            }
        }
        
        return otherSum > k;
    }
    
    public static int solve(String s, int k) {
        int res = Integer.MIN_VALUE;
        int l = 0;
        int n = s.length();
        // key - 字符串 val - 频次
        HashMap<Character, Integer> m = new HashMap<>();
        
        for (int r = 0; r < n; r++) {
            char rc = s.charAt(r);
            m.merge(rc, 1, Integer::sum);
            
            while (isValid(m, k)) {
                // 当不合法时 缩左边界
                char lc = s.charAt(l);
                m.merge(lc, -1, Integer::sum);
                if (l + 1 < n) {
                    l++;
                }
            }
            
            int span = r - l + 1;
            res = Math.max(res, span);
        }
        return res;
    }
    
    static void main() {
        String s = "ABAB";
        int k = 2;
        // 4
        System.out.println(solve(s, k));
        
        String s1 = "ABCDE";
        int k1 = 1;
        // 2
        System.out.println(solve(s1, k1));
        
        String s2 = "BBBBBCBBBB";
        // 10
        int k2 = 2;
        System.out.println(solve(s2, k2));
        
        String s3 = "AABBBCC";
        int k3 = 0;
        // 3
        System.out.println(solve(s3, k3));
    }
}
