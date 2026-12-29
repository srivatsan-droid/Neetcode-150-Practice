package com.DSA.Revision.SlidingWindow1;

import java.util.*;
public class FruitsBaskets {
    public int totalFruit(int[] fruits) {
        int r=0, l=0, maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        while(r < fruits.length){
            map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

            if(map.size() > 2){
                map.put(fruits[l], map.get(fruits[l])-1);
                if(map.get(fruits[l]) == 0) map.remove(fruits[l]);
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }

        return maxLen;
    }
    public static void main(String[] args) {
        FruitsBaskets obj = new FruitsBaskets();

        int fruits[] = {1, 2, 1, 2, 3};

        int ans = obj.totalFruit(fruits);

        System.out.println("Maximum Fruits: " + ans);
    }
}
