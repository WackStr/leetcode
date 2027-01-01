package com.wackstr.leetcode;

/*
2027-01-01
 */
public class BadVersion_278 {

    private boolean isBadVersion(int version){
        return version >= 10;
    }

    public int firstBadVersion(int n){
        int left = 0;
        int right = n;
        int mid;
        while(left < right){
            mid = left + (right - left)/2;
            if(isBadVersion(mid)) right = mid;
            else left = mid + 1;
        }
        return left;
    }
}
