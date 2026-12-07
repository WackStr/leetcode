package com.wackstr.leetcode;

/*
2026-12-07 2086
 */
public class FeedHamster_2086 {

    private static final char HAMSTER = 'H';
    private static final char EMPTY = '.';
    private static final char FOOD = 'F';

    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        if(n == 1) return arr[0] == HAMSTER ? -1 : 0;
        if(arr[0] == HAMSTER && arr[1] == HAMSTER || arr[n-1] == HAMSTER && arr[n-2] == HAMSTER) return -1;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == HAMSTER) {
                if (i > 0 && arr[i - 1] == FOOD) continue;
                if (i < n - 1 && arr[i + 1] == EMPTY) {
                    arr[i + 1] = FOOD;
                    cnt++;
                    continue;
                }
                if (i > 0 && arr[i-1] == EMPTY) {
                    arr[i-1] = FOOD;
                    cnt++;
                    continue;
                }
                return -1;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        String hamsters = "H..H";
        FeedHamster_2086 sol = new FeedHamster_2086();
        System.out.println(sol.minimumBuckets(hamsters));
    }
}
