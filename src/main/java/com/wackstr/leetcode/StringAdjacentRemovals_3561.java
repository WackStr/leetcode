package com.wackstr.leetcode;

import java.util.ArrayDeque;

/*
2026-12-05 3561
 */
public class StringAdjacentRemovals_3561 {

    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }

    public static void main(String[] args) {
        String s = "abc";
        StringAdjacentRemovals_3561 sol = new StringAdjacentRemovals_3561();
        System.out.println(sol.resultingString(s));
    }
}
