package com.wackstr.leetcode;

/*
2026-12-28 3964
 */
public class RoadIllumination_3964 {

    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diffs = new int[n+1];
        int res = 0;
        int span = 0;
        int curr = 0;

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if(v > 0){
                diffs[Math.max(i - v, 0)]++;
                diffs[Math.min(i + v + 1, n)]--;
            }
        }

        for (int i = 0; i < n; i++) {
            int diff = diffs[i];
            curr += diff;
            if (curr == 0) {
                span++;
            } else {
                res += ((span + 2) / 3);
                span = 0;
            }
        }
        res += ((span + 2) / 3);

        return res;
    }

    public static void main(String[] args) {
        int[] lights = new int[]{0, 0, 0, 2, 0};
        RoadIllumination_3964 sol = new RoadIllumination_3964();
        System.out.println(sol.minLights(lights));
    }

}
