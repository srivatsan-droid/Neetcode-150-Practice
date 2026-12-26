package com.DSA.Revision.TwoPointers1;

import java.util.Arrays;

public class SquaresOfArray {
    public static int[] squares(int nums[]) {
        int ans[] = new int[nums.length];
        int left = 0,right = nums.length - 1;
        for(int i = nums.length - 1;i >= 0;i--){
            if(Math.abs(nums[left]) < Math.abs(nums[right])) {
                ans[i] = nums[left] * nums[left];
                left++;
            }
            else{
                ans[i] = nums[right] * nums[right];
                right--;
            }
        }
        Arrays.sort(ans);
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {-4,-1,0,3,10};
        int ans[] = squares(nums);
        for(int i = 0;i < ans.length;i++) {
            System.out.println(ans[i] + " ");
        }
    }
}
