/**
 * Codility: MaxCounters
 *
 * Description:
 * You are given N counters, initially set to 0, and you have two possible operations on them:
 * - increase(X) − counter X is increased by 1,
 * - max counter − all counters are set to the maximum value of any counter.
 *
 * Calculate the value of every counter after all operations.
 *
 * Example 1:
 * Input: N = 5, A = [3, 4, 4, 6, 1, 4, 4]
 * Output: [3, 2, 2, 4, 2]
 *
 * Example 2:
 * Input: N = 3, A = [1, 2, 3, 4]
 * Output: [1, 1, 1]
 */
package org.example;

import java.util.Arrays;

/**
 * You are given N counters, initially set to 0, and you have two possible operations on them:
 *
 * increase(X) − counter X is increased by 1,
 *
 * max counter − all counters are set to the maximum value of any counter.
 *
 * A non-empty array A of M integers is given. This array represents consecutive operations:
 *
 * if A[K] = X, such that 1 ≤ X ≤ N, then operation K is increase(X),
 *
 * if A[K] = N + 1 then operation K is max counter.
 *
 * Calculate the value of every counter after all operations.
 */
public class MaxCounters {

    public static void main(String[] args) {
        int[] a1 = {3, 4, 4, 6, 1, 4, 4}; // N = 5
        System.out.println("Expected: [3, 2, 2, 4, 2]:" + Arrays.toString(solution(5, a1)));
        int[] a2 = {1, 2, 3, 4}; // N = 3
        System.out.println("Expected: [1, 1, 1]:" + Arrays.toString(solution(3, a2)));
        int[] a3 = {3, 3, 3}; // N = 2
        System.out.println("Expected: [0, 0]:" + Arrays.toString(solution(2, a3)));
    }

    private static int[] solution(int n, int[] a) {
        int[] counters = new int[n];
        int max = 0;
        int current = 0;

        for (int i = 0; i < a.length; i++) {
            int counterIdx =  a[i];
            // check 1 <= val <= N
            if (counterIdx >= 1 && counterIdx <= n) {
                // update current
                if (counters[counterIdx - 1] < current) {
                    counters[counterIdx - 1] = current;
                }
                // increase counter
                counters[counterIdx - 1]++;
                // update max value
                if (counters[counterIdx - 1] > max) {
                    max = counters[counterIdx - 1];
                }
            } else if (counterIdx == n + 1) {
                // Max counters operation
                current = max;
            }
        }
        // final phase, just if max counter op on the last iteration.
        for (int i = 0; i < counters.length; i++) {
            if (counters[i] < current) {
                counters[i] = current;
            }
        }

        return counters;
    }
}
