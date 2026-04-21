/**
 * Codility: MissingInteger
 *
 * Description:
 * Find the smallest positive integer that does not occur in a given sequence.
 *
 * Given an array A of N integers, returns the smallest positive integer (greater than 0)
 * that does not occur in A.
 *
 * Example 1:
 * Input: A = [1, 3, 6, 4, 1, 2]
 * Output: 5
 *
 * Example 2:
 * Input: A = [1, 2, 3]
 * Output: 4
 */
package org.example;

import java.util.HashSet;
import java.util.Set;

public class MissingInteger {

    public static void main(String[] args) {
        int[] ie1 = {1, 3, 6, 4, 1, 2};
        System.out.println("Expected 5:" + solutionWithBoolean(ie1));
        System.out.println("Expected 5:" + solutionWithSet(ie1));
        int[] ie2 = {1, 2, 3};
        System.out.println("Expected 4:" + solutionWithBoolean(ie2));
        System.out.println("Expected 4:" + solutionWithSet(ie2));
        int[] ie3 = {-1, -3};
        System.out.println("Expected 1:" + solutionWithBoolean(ie3));
        System.out.println("Expected 1:" + solutionWithSet(ie3));
    }

    private static int solutionWithSet(int[] arr) {
        Set<Integer> preset = new HashSet<>();
        // Add all into set
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                // add just positive numbers
                preset.add(arr[i]);
            }
        }
        // find smallest number
        int smallest = 1;
        while (preset.contains(smallest)) {
            smallest++;
        }
        return smallest;
    }

    private static int solutionWithBoolean(int[] arr) {
        boolean[] present = new boolean[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            // if is positive and is less than arr.length
            if (arr[i] > 0 && arr[i] <= arr.length) {
                present[arr[i]] = true;
            }
        }
        // find next
        for (int i = 1; i < present.length; i++) {
            if (!present[i]) {
                // if present is not checked
                return i;
            }
        }
        // return next
        return arr.length + 1;
    }
}
