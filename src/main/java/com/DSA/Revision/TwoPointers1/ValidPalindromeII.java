package com.DSA.Revision.TwoPointers1;

public class ValidPalindromeII {
    public static boolean isPalindrome(String s) {
        int left = 0,right = s.length() - 1;
        while(left < right) {
            if(s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            }
            else {
                return CheckPalindrome(s,left++,right) || CheckPalindrome(s,left,right--);
            }
        }
        return true;
    }
    private static boolean CheckPalindrome(String s,int left,int right) {
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "abca";
        boolean ans = isPalindrome(s);
        System.out.println(ans);
    }
}
