package com.wackstr.leetcode;

/*
2026-12-13 1844
 */
public class ReplaceChars_1844 {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        for (int i = 1; i < n; i += 2) {
            arr[i] =  (char)(arr[i - 1] + (int) (arr[i] - '0'));
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        String s = "a1c1e1";
        ReplaceChars_1844 sol = new ReplaceChars_1844();
        System.out.println(sol.replaceDigits(s));
    }
}
