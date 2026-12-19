package com.wackstr.leetcode;

/*
2026-12-19 1961
 */
public class ArrayPrefix_1961 {
    public boolean isPrefixString(String s, String[] words) {
        int counter = 0;
        for (String word : words) {
            if(!s.startsWith(word, counter)) return false;
            counter += word.length();
            if(counter == s.length()) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        ArrayPrefix_1961 sol = new ArrayPrefix_1961();
        System.out.println(sol.isPrefixString(s, words));
    }
}
