package com.huawei;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class v260805_2_ysy {
    /*
    【26.8.5-2】智能广播合并台号--【滑动窗口】--三刷20min
    题目描述
    某社区有多条广播线路，每条线路用一个大写英文字母编号表示 (A-Z)。
    当发送广播时，为减少操作次数，会将连续相邻编号且满足一定个数的线路合并为一个区间，用“起始编号-结束编号”的简写形式表示；不连续或不满足个数的线路则单独列出。
    合并后的结果要求按字母升序排列，各项之间用一个逗号分隔。
    
    具体合并规则如下：
    
    若连续的线路编号个数 ≥3 个，则合并为一个区间，格式为 起始-结束（如 B-F 表示 B、C、D、E、F 五条线路）
    若连续线路编号个数 =2 个，不合并，仍各自单独列出（如 AB 两个编号写成 A,B）
    若连续线路编号个数 =1 个，单独列出（如 G）
    不连续的线路之间各自处理，互不影响
    
    输入描述
    第一行输入整数 n，表示需要广播的线路条数。
    第二行输入 n 个大写字母，空格分隔，表示发送广播的线路编号。字母可能重复，但合并时每个编号只计一次。
    
    输出描述
    输出一个字符串，表示合并后的广播线路列表，按字母升序排列，项间用逗号分隔。
    约束：1≤n≤26，字母范围为 A-Z（仅大写）。输入字母可能有重复，需去重后排序再合并。
    */
    static String solve(String[] s) {
        // 1.去重+排序
        TreeSet<Character> set = new TreeSet<>();
        for (String curStr : s) {
            if (curStr.isEmpty()) {
                continue;
            }
            set.add(curStr.charAt(0));
        }
        
        
        List<Character> list = new ArrayList<>(set);
        // System.out.println(list);
        
        int n = list.size();
        if (n == 1) {
            return String.valueOf(list.get(0));
        }
        if (n == 2) {
            return list.get(0) + "," + list.get(1);
        }
        
        int curLen = 0;
        StringBuilder sb = new StringBuilder();
        
        int left = 0;
        int right;
        for (right = 1; right < list.size(); right++) {
            if (list.get(right) - list.get(right - 1) == 1) {
                curLen = right - left + 1;
                continue;
            }
            if (list.get(right) - list.get(right - 1) > 1) {
                if (curLen == 1) {
                    sb.append(list.get(right - 1));
                } else if (curLen == 2) {
                    sb.append(list.get(right - 2)).append(",").append(list.get(right - 1));
                } else {
                    sb.append(list.get(left)).append("-").append(list.get(right - 1));
                }
                
                sb.append(",");
                
                left = right;
            }
        }
        
        // 最后一段加上
        if (curLen == 1) {
            sb.append(list.get(right - 1));
        } else if (curLen == 2) {
            sb.append(list.get(right - 2)).append(",").append(list.get(right - 1));
        } else {
            sb.append(list.get(left)).append("-").append(list.get(right - 1));
        }
        
        return sb.toString();
    }
    
    static void main() {
        String[] s = {"G", "B", "A", "F", "D", "C", "B", "Z", "O", "P", "Q", "X", "Y"};
        // "A-D,F,G,O-Q,X-Z"
        System.out.println(solve(s));
        
        String[] s1 = {"A"};
        // "A"
        System.out.println(solve(s1));
        
        String[] arr1 = {"G", "B", "A", "F", "D", "C"};
        // "A-D,F,G"
        System.out.println(solve(arr1));
        
        String[] arr2 = {"A", "C", "B"};
        // "A-C"
        System.out.println(solve(arr2));
        
        String[] arr3 = {"A", "A", "B", "B"};
        // "A,B"
        System.out.println(solve(arr3));
        
        String[] arr4 = {"Z"};
        // "Z"
        System.out.println(solve(arr4));
        
        String[] arr5 = {"M", "N"};
        // "M,N"
        System.out.println(solve(arr5));
        
        String[] arr6 = {"X", "Y", "Z"};
        // "X-Z"
        System.out.println(solve(arr6));
    }
}
