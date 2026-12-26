package com.DSA.Revision.TwoPointers1;

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        String cleanedString = s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        int left = 0,right = cleanedString.length() - 1;
        while(left <= right) {
            if(cleanedString.charAt(left) != cleanedString.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void printPalindromicString(String s) {
        for(int i = 0;i < s.length();i++) {
            System.out.println(s.charAt(i));
        }
    }
    public static void main(String[] args) {
        String s  = "A man, a plan, a canal: Panama";
        boolean ans = isPalindrome(s);
        System.out.println(ans);
        printPalindromicString(s);
    }
}
