package com.wackstr.leetcode;

import java.util.ArrayList;
import java.util.List;

/*
2026-12-26 3842
 */
public class ToggleLights_3842 {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] toggles = new boolean[101];
        List<Integer> res = new ArrayList<>();
        for (Integer bulb : bulbs) {
            toggles[bulb] = !toggles[bulb];
        }
        for (int i = 0; i < toggles.length; i++) {
            if(toggles[i]) res.add(i);
        }
        return res;
    }
}
