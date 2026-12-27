package com.DSA.Revision.TwoPointers1;

public class MergeSortedArray {

    public static void merge(int nums1[], int m, int nums2[], int n) {

        int temp[] = new int[m + n];

        int i = 0, j = 0, k = 0;

        // Compare elements from both arrays
        while (i < m && j < n) {

            if (nums1[i] <= nums2[j]) {
                temp[k] = nums1[i];
                i++;
            } else {
                temp[k] = nums2[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from nums1
        while (i < m) {
            temp[k] = nums1[i];
            i++;
            k++;
        }

        // Copy remaining elements from nums2
        while (j < n) {
            temp[k] = nums2[j];
            j++;
            k++;
        }

        // Copy temporary array back into nums1
        for (int x = 0; x < m + n; x++) {
            nums1[x] = temp[x];
        }
    }

    public static void mergeOptimized(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1,j = n - 1,k = m + n - 1;
        while(j >= 0) {
            if(i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            }
            else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {

        int nums1[] = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int nums2[] = {2, 5, 6};
        int n = 3;

        mergeOptimized(nums1, m, nums2, n);

        for (int num : nums1) {
            System.out.print(num + " ");
        }
    }
}