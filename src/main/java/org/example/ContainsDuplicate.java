/**
 * LeetCode 217: Contains Duplicate
 *
 * Description:
 * Given an integer array nums, return true if any value appears at least twice in the array,
 * and return false if every element is distinct.
 *
 * Example 1:
 * Input: nums = [1,2,3,1]
 * Output: true
 *
 * Example 2:
 * Input: nums = [1,2,3,4]
 * Output: false
 */
package org.example;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static void main(String[] args) {
        int[] duplicates = {1, 2, 3, 4, 5, 1};
        System.out.println("true:" + containsDuplicate(duplicates));
        int[] noDuplicates = {1, 2, 3, 4, 5, 6};
        System.out.println("false:" + containsDuplicate(noDuplicates));
    }

    static boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!set.add(nums[i])) {
                return true;
            }
        }
        return false;
    }
}
