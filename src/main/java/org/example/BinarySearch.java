/**
 * LeetCode 704: Binary Search
 *
 * Description:
 * Given an array of integers nums which is sorted in ascending order, and an integer target,
 * write a function to search target in nums. If target exists, then return its index.
 * Otherwise, return -1.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Example 1:
 * Input: nums = [-1,0,3,5,9,12], target = 9
 * Output: 4
 * Explanation: 9 exists in nums and its index is 4
 *
 * Example 2:
 * Input: nums = [-1,0,3,5,9,12], target = 2
 * Output: -1
 * Explanation: 2 does not exist in nums so return -1
 */
package org.example;

import java.util.Arrays;

/**
 * Binary Search implementation.
 *
 * This algorithm finds the position of a target value within a sorted array.
 *
 * 1. Find the middle element of the array.
 * 2. If the middle element is equal to the target, return the index.
 * 3. If the middle element is less than the target, search in the right half.
 * 4. If the middle element is greater than the target, search in the left half.
 * 5. Repeat until the target is found or the subarray size is zero.
 *
 */
public class BinarySearch {

    /**
     * My Binary Search Implementation.
     * @param arr Sorted array of integers
     * @param target Target integer to find
     * @return Index of target if found, otherwise -1
     */
    static int myBinarySearch(int[]arr, int target) {
        int left = 0;
        int right = arr.length -1;
        while (left <= right) {
            int mid = left + (right - left ) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                // right side
                left = mid + 1;
            } else {
                // left side
                right = mid -1;
            }
        }
        // Not found
        return -1;
    }

    static int binarySearch(int[]arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid; // Target found
            }
            if (arr[mid] < target) {
                // left side
                left = mid + 1;
            } else {
                // right side
                right = mid -1;
            }
        }
        // target not found
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {45, 76, 12, 45, 89, 0, 1, 23, 98, 14};
        int target = 89;
        // short array
        int[] sortedArr = Arrays.stream(arr).sorted().toArray();
        System.out.println("Sorted Array: " + Arrays.toString(sortedArr));
//        int result = binarySearch(sortedArr, target);
        int result = myBinarySearch(sortedArr, target);
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}
