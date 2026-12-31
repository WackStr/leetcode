package com.wackstr.leetcode;

/*
2026-12-31 1791
 */
public class StarGraph_1791 {
    public int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
            return edges[0][0];
        }
        else{
            return edges[0][1];
        }
    }

    public static void main(String[] args) {
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
        StarGraph_1791 sol = new StarGraph_1791();
        System.out.println(sol.findCenter(edges));
    }
}
