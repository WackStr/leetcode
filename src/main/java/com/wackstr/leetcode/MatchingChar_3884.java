package com.wackstr.leetcode;

/*
2026-12-04 3884
 */
public class MatchingChar_3884 {
    public int firstMatchingIndex(String s){
        char[] arr = s.toCharArray();
        int n = arr.length;
        for (int i = 0; i < (n + 1)/2; i++) {
            if(arr[i] == arr[n - i - 1]) return i;
        }
        return -1;
    }
}
