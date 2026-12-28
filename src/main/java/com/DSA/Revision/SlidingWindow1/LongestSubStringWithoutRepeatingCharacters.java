package com.DSA.Revision.SlidingWindow1;

import java.util.*;
public class LongestSubStringWithoutRepeatingCharacters {
    public static int longest(String s) {
        int left = 0,maxChar = 0;
        Set<Character> set = new HashSet<>();
        for(int right = 0;right < s.length();right++) {
            while(set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxChar = Math.max(maxChar,right - left + 1);
        }
        return maxChar;
    }
    public static void main(String[] args) {
        String s = "abcabcbb";
        int ans = longest(s);
        System.out.println(ans);
    }
}
