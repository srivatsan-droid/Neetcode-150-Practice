package com.DSA.Revision.SlidingWindow1;

public class MaximumAverageSubArray {
    public static double maxAvg(int nums[],int k) {
        int sum = 0;
        for(int i = 0;i < k;i++)
            sum += nums[i];

        int windowSum = sum;
        int maxSum = sum;
        for(int i = k;i < nums.length;i++) {
            windowSum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum,windowSum);
        }
        return (double) maxSum / k;
    }
    public static void main(String[] args) {
        int nums[] = {5};
        int k = 1;
        double ans = maxAvg(nums,k);
        System.out.println(ans);
    }
}
