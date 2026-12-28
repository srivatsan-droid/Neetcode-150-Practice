package com.DSA.Revision.SlidingWindow1;

public class AverageGreaterThanThreshold {
    public static int averageThreshold(int arr[],int k,int threshold) {
        int cnt = 0,sum = 0;
        for(int i = 0;i < k;i++) {
            sum += arr[i];
        }
        int target = k * threshold;
        if(sum >= target) {
            cnt++;
        }
        for(int i = k;i < arr.length;i++) {
            sum += arr[i] - arr[i - k];
            if(sum >= target) {
                cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        int arr[] = {2,2,2,2,5,5,5,8};
        int k = 3;
        int threshold = 4;
        System.out.println(averageThreshold(arr,k,threshold));
    }
}
