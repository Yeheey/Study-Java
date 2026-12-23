package com.itheima.algorithm.sort;

import java.util.Arrays;

// 希尔排序
public class Shell {
    /* 对数组a中的元素进行排序 */
    public static void sort(Comparable[] a) {
        int N = a.length;
        // 确定增长量h的最大值
        int h = 1;
        while (h < N / 2) {
            h = h * 2 + 1;
        }
        // 当增长量h小于1，排序结束
        while (h >= 1) {
            // 找到待插入的元素
            for (int i = h; i < N; i++) {
                // a[i]就是待插入的元素
                // 把a[i]插入到a[i-h],a[i-2h],a[i-3h]...序列中
                for (int j = i; j >= h; j -= h) {
                    // a[j] 和前面间隔h的元素比较
                    if (greater(a[j - h], a[j])) {
                        exchange(a, j, j - h);
                    } else {
                        break;
                    }
                }
            }
            // 【修正位置】这一组步长处理完，再缩小 h
            h /= 2;
        }
    }
    
    /* 比较v元素是否大于w元素 */
    private static boolean greater(Comparable v, Comparable w) {
        return v.compareTo(w) > 0;
    }
    
    /* 数组元素i和j交换位置 */
    private static void exchange(Comparable[] a, int i, int j) {
        Comparable t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    // 测试放同一个类里，或者单独新建 Test.java
    public static void main(String[] args) {
        Integer[] a = {9, 1, 2, 5, 7, 4, 8, 6, 3, 5};
        Shell.sort(a);
        System.out.println(Arrays.toString(a));
    }
}
