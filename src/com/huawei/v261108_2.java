package com.huawei;

import java.util.ArrayList;
import java.util.List;

public class v261108_2 {
    /*
        【26.11.08-2】【HTTP 访问日志峰值请求数】--【滑动窗口】
        题目描述
        网关为每个到达的HTTP请求记录一行访问日志（含方法、路径、时间戳）。
        给定按到达顺序排列的日志与窗口大小windowMs，以每条请求的时间戳作为窗口左端点 t，
        求半开窗口 [t, t+windowMs) 内最多包含多少条请求。
        
        输入
        输入为一个字符串，格式为 "windowMs METHOD PATH TIMESTAMP METHOD PATH TIMESTAMP ..."：首字段为 windowMs，
        其后每三个字段为一条请求（METHOD、PATH、TIMESTAMP），字段之间以单个空格分隔。
        
        输出
        返回一个整数值：所有以请求时间戳为左端点的窗口中，包含请求数的最大值；windowMs = 0 或无请求时返回 0。
        
        数据范围
            - 0 <= windowMs <= 10^9
            - 0 <= TIMESTAMP <= 10^9，且按到达顺序非递减（允许同一毫秒有多条请求）
            - METHOD、PATH 均不含空格
            */
    public static int solve(String s) {
        if (s.isEmpty()) {
            return 0;
        }
        String[] arr = s.split(" ");
        List<Integer> time = new ArrayList<>();
        
        // 窗口大小windowMs
        int windowMs = Integer.parseInt(arr[0]);
        if (arr.length < 4 || windowMs == 0) {
            return 0;
        }
        for (int i = 3; i < arr.length; i += 3) {
            time.add(Integer.valueOf(arr[i]));
        }
        
        // System.out.println("time" + time);
        
        int res = Integer.MIN_VALUE;
        int left = 0;
        int right = 0;
        int n = time.size();
        while (left <= right && right < n) {
            int start = time.get(left);
            int end = start + windowMs;
            
            if (time.get(right) < end) {
                right++;
            } else {
                left++;
            }
            
            int span = right - left;
            res = Math.max(res, span);
        }
        
        return res;
    }
    
    static void main() {
        String s1 = "1000 GET /api/users 1000 GET /api/users 1200 POST /login 1500 GET /api/users 1800 GET /api/users 2050";
        System.out.println(solve(s1)); // 4
        
        String s2 = "1000 GET /api/users 1000 POST /login 1000 GET /api/orders 1000 GET /api/users 2000 GET /api/users 2500";
        System.out.println(solve(s2)); // 3
        
        String s3 = "0 GET /api/users 1000 GET /api/users 2000";
        System.out.println(solve(s3)); // 0
        
        String s4 = "1000 GET /a 0";
        System.out.println(solve(s4)); // 1
    }
}
