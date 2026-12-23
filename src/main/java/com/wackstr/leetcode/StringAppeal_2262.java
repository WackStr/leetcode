package com.wackstr.leetcode;

import java.util.Arrays;

/*
2026-12-23 2262
 */
public class StringAppeal_2262 {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0;
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i - last[c];
            ans += sum;
            last[c] = i;
        }
        return ans;
    }
}
