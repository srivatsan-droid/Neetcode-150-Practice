package com.DSA.Revision.TwoPointers1;

public class MoveZeros {
    public static void moveZeros(int nums[]) {
        int left = 0;
        for(int right = 1;right < nums.length;right++) {
            if(nums[right] != 0) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
            }
        }
    }
    public static void printArray(int nums[]) {
        for(int i = 0;i < nums.length;i++) {
            System.out.println(nums[i] + " ");
        }
    }
    public static void main(String[] args) {
        int nums[] = {0,1,0,3,12};
        moveZeros(nums);
        printArray(nums);
    }
}
