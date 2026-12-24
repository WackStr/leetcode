package com.wackstr.leetcode;

import java.util.Arrays;

/*
2026-12-24 319
 */
public class BulbToggle_319 {
    public int bulbSwitch(int n){
        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {
        int n = 3;
        BulbToggle_319 sol = new BulbToggle_319();
        System.out.println(sol.bulbSwitch(n));
    }
}
