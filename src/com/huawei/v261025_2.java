package com.huawei;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class v261025_2 {
    /*
        【视频监控系统】--【贪心】--写20min
        题目描述
        视频监控系统中的每个摄像头都可以通过 Profile 配置多种视频规格，例如不同分辨率和帧率的视频配置。不同配置占用的带宽不同，单位为 Mbps。
        监控中心的总带宽上限为 W Mbps。现给定 n 个摄像头及其可选配置，请为每个摄像头选择一种配置，或者不接入该摄像头，使最终方案满足以下要求：
        
        总带宽占用不超过 W。
        接入的摄像头数量尽可能多。
        在接入数量最多的前提下，总带宽占用尽可能小。
        每个摄像头最多选择一种配置，不接入的摄像头不占用带宽。配置名称仅用于标识，不作为方案优劣的比较依据。
        
        请输出最多能够接入的摄像头数量，以及达到该数量时的最小总带宽占用。
        
        输入描述
        第一行输入两个整数 n 和 W，以空格分隔，分别表示摄像头数量和总带宽上限。
        接下来 n 行，每行描述一个摄像头，格式为：
        摄像头标识 配置名1 带宽1 配置名2 带宽2 ...
        摄像头标识和配置名均不包含空格。配置名与对应带宽成对出现，各项之间以空格分隔。每个摄像头至少有一种配置，不同摄像头的配置数量可以不同。每行不额外输入配置数量。
        n 为正整数，W 为非负整数，每种配置占用的带宽为正整数。
        整理说明：截图未显示完整的数值上限，因此不补写未确认的原题数据范围。本整理版使用 64 位有符号整数表示 W 和各配置带宽。
        
        输出描述
        输出一行两个整数，以一个英文空格分隔，依次表示最大接入数量和该数量下的最小总带宽占用。
        
        本整理版约定，无法接入任何摄像头时输出 0 0。输出不带方括号、逗号或引号。
        */
    static int findMin(String[] arr) {
        int min = Integer.MAX_VALUE;
        for (int i = 2; i < arr.length; i += 2) {
            min = Math.min(min, Integer.parseInt(arr[i]));
        }
        return min;
    }
    
    public static String solve(int n, int w, String[] profiles) {
        if (profiles.length == 0) {
            return "0 0";
        }
        
        HashMap<String, Long> map = new HashMap<>(); // key-摄像头标识 value-最小配置带宽
        for (String s : profiles) {
            String[] arr = s.split(" ");
            String name = arr[0];
            long minVal = findMin(arr);
            map.put(name, minVal);
            // System.out.println(Arrays.toString(arr));
            // System.out.println("min:" + minVal);
        }
        
        List<Long> list = new ArrayList<>();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            long val = entry.getValue();
            list.add(val);
        }
        list.sort((a, b) -> Math.toIntExact(a - b));
        // System.out.println(list);
        
        int count = 0;
        long width = 0;
        // 先加上第一个
        if (list.get(0) <= w) {
            count++;
            width += list.get(0);
        }
        
        for (int i = 1; i < n; i++) {
            if (list.get(i) <= w && width + list.get(i) <= w) {
                width += list.get(i);
                count++;
            }
        }
        
        return count + " " + width;
    }
    
    public static void main(String[] args) {
        int n = 3;
        int w = 6;
        String[] profiles = {"cam01 1080P30 6 720P15 2", "cam02 720P30 3 VGA30 1", "cam03 VGA30 1"};
        // 3 4
        System.out.println(solve(n, w, profiles));
        
        int n1 = 3;
        int w1 = 3;
        String[] profiles1 = {"cam01 HIGH 6 LOW 2", "cam02 HIGH 3 LOW 1", "cam03 LOW 1"};
        // 2 2
        System.out.println(solve(n1, w1, profiles1));
    }
}
