package com.DSA.Revision.TwoPointers1;

public class ReverseString {
    public static void reverse(char[] s) {
        int left = 0,right = s.length - 1;
        while(left <= right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    public static void printArray(char[] s) {
        for(int i = 0;i < s.length;i++) {
            System.out.println(s[i] + " ");
        }
    }
    public static void main(String[] args) {
        char[] s = {'h','e','l','l','o'};
        reverse(s);
        printArray(s);
    }
}
