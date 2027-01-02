package com.wackstr.leetcode;

/*
2027-01-02 1796
 */
public class SecondLargestDigit_1796 {
    public int secondHighest(String s){
        boolean[] chars = new boolean[10];
        char[] arr = s.toCharArray();
        boolean foundOne = false;
        for (char c : arr) {
            if(c < 'a'){
                chars[c - '0'] = true;
            }
        }
        for (int i = 9; i >= 0; i--) {
            boolean flag = chars[i];
            if(flag){
                if(foundOne) return i;
                foundOne = true;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "dfa12321afd";
        SecondLargestDigit_1796 sol = new SecondLargestDigit_1796();
        System.out.println(sol.secondHighest(s));
    }
}
