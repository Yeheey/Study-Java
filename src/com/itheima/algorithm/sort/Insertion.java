package com.itheima.algorithm.sort;

import static com.itheima.algorithm.sort.SortHelper.exchange;
import static com.itheima.algorithm.sort.SortHelper.greater;

// 插入排序
public class Insertion {
    /*
    对数组a中的元素进行排序
    */
    public static void sort(Comparable[] a) {
        for (int i = 1; i < a.length; i++) {
            // 当前元素为a[i],依次和i前面的元素比较，找到一个小于等于a[i]的元素
            for (int j = i; j > 0; j--) {
                if (greater(a[j - 1], a[j])) {
                    // 交换元素
                    exchange(a, j - 1, j);
                } else {
                    // 找到了该元素，结束
                    break;
                }
            }
        }
    }
}
