package com.wackstr.leetcode;

import java.util.Arrays;

/*
2026-12-22 3545
 */
public class MinimumDeletions_3545 {
    public int minDeletion(String s, int k ){
        int res = 0;
        int[] cnt = new int[26];
        char[] arr = s.toCharArray();
        for (char c : arr) {
            cnt[c-'a']++;
        }
        Arrays.sort(cnt);
        for (int i = 0; i < 26 - k; i++) {
            res += cnt[i];
        }
        return res;
    }
}
