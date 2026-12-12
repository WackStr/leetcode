package com.wackstr.leetcode;

import java.util.Arrays;

/*
2026-12-12 3732
 */
public class MaxProduct_3732 {
    public long maxProduct(int[] nums) {
        if (nums.length < 2) return 0L;
        long a = 0L, b = 0L;
        for (int x : nums) {
            long v = Math.abs((long)x); // cast to long to handle Integer.MIN_VALUE
            if (v > a) {
                b = a;
                a = v;
            } else if (v > b) {
                b = v;
            }
        }
        return 100000L * a * b;
    }
}
