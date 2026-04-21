/**
 * LeetCode 189: Rotate Array
 *
 * Description:
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 *
 * Example 1:
 * Input: nums = [1,2,3,4,5,6,7], k = 3
 * Output: [5,6,7,1,2,3,4]
 *
 * Example 2:
 * Input: nums = [-1,-100,3,99], k = 2
 * Output: [3,99,-1,-100]
 */
package org.example;

import java.util.Arrays;

/**
 * LeetCode: Rotate Array
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 *
 * Example 1:
 * Input: nums = [1,2,3,4,5,6,7], k = 3
 * Output: [5,6,7,1,2,3,4]
 * Explanation:
 * rotate 1 steps to the right: [7,1,2,3,4,5,6]
 * rotate 2 steps to the right: [6,7,1,2,3,4,5]
 * rotate 3 steps to the right: [5,6,7,1,2,3,4]
 */
public class RotateArray {

    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        // normalize k. It always must be between 0 <= k < length
        k = k % nums.length;
        if (k == 0) {
            return;
        }

        // Reversal Algorithm:
        // 1. Reverse the entire array
        // 2. Reverse the first k elements
        // 3. Reverse the rest
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        RotateArray solution = new RotateArray();

        // Test Case 1
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        int k1 = 3;
        System.out.println("Original 1: " + Arrays.toString(nums1) + ", k = " + k1);
        solution.rotate(nums1, k1);
        System.out.println("Rotated 1:  " + Arrays.toString(nums1));

        // Test Case 2
        int[] nums2 = {-1, -100, 3, 99};
        int k2 = 2;
        System.out.println("\nOriginal 2: " + Arrays.toString(nums2) + ", k = " + k2);
        solution.rotate(nums2, k2);
        System.out.println("Rotated 2:  " + Arrays.toString(nums2));
    }
}
