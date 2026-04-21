/**
 * LeetCode 136: Single Number
 *
 * Description:
 * Given a non-empty array of integers nums, every element appears twice except for one.
 * Find that single one.
 *
 * You must implement a solution with a linear runtime complexity and use only constant
 * extra space.
 *
 * Example 1:
 * Input: nums = [2,2,1]
 * Output: 1
 *
 * Example 2:
 * Input: nums = [4,1,2,1,2]
 * Output: 4
 */
package org.example;

import java.util.*;

public class SingleNumber {

    public static void main(String[] args) {
        int[] nums = {2, 1, 3, 4, 1, 2, 3};
        System.out.println(singleNumberWithHashSet(nums));
        int[] nums2 = {2, 1, 3, 4, 1, 1, 1, 1, 2, 3, 2};
        System.out.println(singleNumberWithMap(nums2));
        System.out.println(singleNumberWithXOR(nums));
    }

    static int singleNumberWithXOR(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            // xor operation. 0 XOR a = a || a XOR a = 0
            res ^= nums[i];
        }
        return res;
    }

    static int singleNumberWithMap(int[] nums) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        // iterate over map
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        // not found
        return -1;
    }

    static int singleNumberWithHashSet(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!set.add(nums[i])) {
                // item already exists
                set.remove(nums[i]);
            }
        }
        // returns the unique element
        return set.iterator().next();
    }
}
