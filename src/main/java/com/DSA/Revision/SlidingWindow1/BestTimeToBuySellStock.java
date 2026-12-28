package com.DSA.Revision.SlidingWindow1;

public class BestTimeToBuySellStock {
    public static int findStockBrute(int nums[]) {
        int maxProfit = 0;
        int n = nums.length;
        for(int i = 0;i < n;i++) {
            for(int j = i + 1;j < n;j++) {
                int profit = 0;
                if (nums[i] < nums[j]) {
                    profit = nums[j] - nums[i];
                }
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }
    public static int findStock(int nums[]) {
        int left = 0,right = 1,maxProfit = 0;
        while(right < nums.length) {
            if(nums[right] > nums[left]) {
                int profit = nums[right] - nums[left];
                maxProfit = Math.max(maxProfit,profit);
            }
            else {
                left = right;
            }
            right++;
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int nums[] = {7,6,4,3,1};
        int ans = findStock(nums);
        System.out.println(ans);
    }
}
