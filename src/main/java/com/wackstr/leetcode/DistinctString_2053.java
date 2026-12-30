package com.wackstr.leetcode;

import java.util.*;

/*
2026-12-30 2053
 */
public class DistinctString_2053 {
    public String kthDistinct(String[] arr, int k){
        int curr = 0;
        Map<String, Integer> set = new LinkedHashMap<>();
        for (String s : arr) {
            if(set.containsKey(s)){
                set.put(s, set.get(s) + 1);
            }else{
                set.put(s, 1);
            }
        }
        for (String s : set.keySet()) {
            if(set.get(s) == 1){
                curr++;
                if(curr == k){
                    return s;
                }
            }
        }
        return "";
    }

    public static void main(String[] args) {
        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;
        DistinctString_2053 sol = new DistinctString_2053();
        System.out.println(sol.kthDistinct(arr, k));
    }
}
