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
