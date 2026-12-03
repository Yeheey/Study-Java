package com.huawei;

public class v261011_2_answer {
    /*
        【26.10.11-2】【快递传送带分拣】--【滑动窗口+单调队列】
        --类似【26.8.19-1】基站低能耗时段统计 +【26.11.18】【提交性能异常定位】
        
        题目内容
        某快递分拣中心将一组连续的包裹进行批次处理；每个包裹有一个优先级（如次日达或经济件）。
        我们把这组包裹中极差（即优先级最大值与最小值之差）不超过 K 的批次（即连续子数组）称为「稳定批次」。
        由于批次内包裹优先级差距过大会导致高优先级包裹投递延误，现在需要对给定的一组包裹序列找出其中稳定批次的数量（注意，单个包裹也视为一个稳定批次）。
        形式化地，给定长度为 N 的整数数组 P，求满足 max(P[l], P[l+1], …, P[r]) − min(P[l], P[l+1], …, P[r]) ≤ K 的下标对 0 ≤ l ≤ r < N 的个数。
        
        输入描述
        输入只有一行，形如：N,K,[p0,p1,...,p(N-1)]
        即先给出整数 N 与 K，两者之间用半角逗号分隔；随后用方括号包住整个优先级数组，数组元素之间也用半角逗号分隔。
        逗号之后可能带有空格（本题官方样例中不带空格，如 4,2,[1,3,2,4]），你的读入代码需要容忍任意多余空白。
        
        取值范围：
            1 ≤ N ≤ 10^5；
            0 ≤ K ≤ 10^9；
            1 ≤ P[i] ≤ 10^9。
        数据保证数组长度恰好为 N，且答案在 64 位整数范围内。
        
        输出描述
        输出一行一个十进制整数，表示极差不超过 K 的连续子数组个数。
        */
    
    // 优先级最大值与最小值之差不超过 K
    public static long solve(int n, int limit, int[] priorities) {
        int[] maxQueue = new int[n], minQueue = new int[n];
        int maxHead = 0, maxTail = 0, minHead = 0, minTail = 0;
        int left = 0;
        long answer = 0;
        // 队首分别保存窗口中最大值和最小值的下标。
        for (int right = 0; right < n; ++right) {
            while (maxTail > maxHead && priorities[maxQueue[maxTail - 1]] <= priorities[right]) {
                --maxTail;
            }
            while (minTail > minHead && priorities[minQueue[minTail - 1]] >= priorities[right]) {
                --minTail;
            }
            maxQueue[maxTail++] = right;
            minQueue[minTail++] = right;
            
            // 极差超限时，直接越过两个极值中更靠左的一个。
            while (priorities[maxQueue[maxHead]] - priorities[minQueue[minHead]] > limit) {
                if (maxQueue[maxHead] < minQueue[minHead]) {
                    left = maxQueue[maxHead] + 1;
                    ++maxHead;
                } else {
                    left = minQueue[minHead] + 1;
                    ++minHead;
                }
            }
            // 从 left 到 right 的每个位置都能作为合法起点。
            answer += right - left + 1;
        }
        return answer;
    }
    
    static void main() {
        int n = 4;
        int k = 2;
        int[] inputs = {1, 3, 2, 4};
        // 9
        System.out.println(solve(n, k, inputs));
        
        int n1 = 3;
        int k1 = 0;
        int[] inputs1 = {1, 2, 1};
        // 3
        System.out.println(solve(n1, k1, inputs1));
    }
}
