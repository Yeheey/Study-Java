package com.itheima.algorithm.sort;

import java.util.Arrays;

import static com.itheima.algorithm.sort.SortHelper.exchange;
import static com.itheima.algorithm.sort.SortHelper.greater;

// 选择排序
public class Selection {
    /*
    对数组a中的元素进行排序
    */
    public static void sort(Comparable[] a) {
        for (int i = 0; i <= a.length - 2; i++) {
            // 假定本次遍历，最小值所在的索引是i
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (greater(a[minIndex], a[j])) {
                    // 跟换最小值所在的索引
                    minIndex = j;
                }
            }
            // 交换i索引处和minIndex索引处的值
            exchange(a, i, minIndex);
        }
    }
    
    // 测试代码
    public static void main(String[] args) {
        Integer[] a = {4, 6, 8, 7, 9, 2, 10, 1};
        Selection.sort(a);
        System.out.println(Arrays.toString(a));
    }
}

