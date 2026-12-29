package com.DSA.Revision.SlidingWindow1;

public class MinSizeSubArraySum {
    public static int minSizeSum(int nums[],int target) {
        int left = 0,sum = 0,min = Integer.MAX_VALUE;
        for(int right = 0;right < nums.length;right++) {
            sum += nums[right];
            int windowSize = 0;
            while (sum >= target) {
                windowSize = right - left + 1;
                sum -= nums[left];
                left++;
                min = Math.min(min, windowSize);
            }
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }
    public static void main(String[] args) {
        int nums[] = {2,3,1,2,4,3};
        int target = 7;
        int ans = minSizeSum(nums,target);
        System.out.println(ans);
    }
}
