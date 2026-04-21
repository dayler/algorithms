package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        // nums = [2,7,11,15], target = 9
        int[] res = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println(Arrays.toString(res));
    }

    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            // get complement
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                // return indexes
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        // return empty array
        return new int[]{};
    }

}
