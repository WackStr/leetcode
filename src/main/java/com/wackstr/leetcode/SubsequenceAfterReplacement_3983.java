package com.wackstr.leetcode;

import java.util.Arrays;

/*
2026-12-11 3983
 */
public class SubsequenceAfterReplacement_3983 {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
                m = t.length();
        if (n > m) {
            return false;
        }

        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;
        int j = m - 1;
        for (int i = n - 1; i >= 1; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            suf[i] = j;
            j--;
        }

        int pre = -1;
        for (int i = 0; i < n; i++) {
            if (suf[i + 1] - pre >= 2) {
                return true;
            }
            pre++;
            while (pre < m && t.charAt(pre) != s.charAt(i)) {
                pre++;
            }
            if (pre >= m) {
                break;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String s = "qo";
        String t = "npnmq";
        SubsequenceAfterReplacement_3983 sol = new SubsequenceAfterReplacement_3983();
        System.out.println(sol.canMakeSubsequence(s,t));
    }
}
