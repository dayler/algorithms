/**
 * Codility: GenomicRangeQuery
 *
 * Description:
 * A DNA sequence can be represented as a string consisting of the letters A, C, G and T,
 * which correspond to the types of successive nucleotides in the sequence. Each nucleotide
 * has an impact factor, which is an integer. Nucleotides A, C, G and T have impact factors
 * of 1, 2, 3 and 4, respectively.
 *
 * What is the minimal impact factor of nucleotides contained in a particular part of the
 * given DNA sequence?
 *
 * Example 1:
 * Input: S = "CAGCCTA", P = [2, 5, 0], Q = [4, 5, 6]
 * Output: [2, 4, 1]
 *
 * Example 2:
 * Input: S = "AAAA", P = [0, 1], Q = [1, 3]
 * Output: [1, 1]
 */
package org.example;

import java.util.Arrays;

/**
 * A DNA sequence can be represented as a string consisting of the letters A, C, G and T, which correspond to the types
 * of successive nucleotides in the sequence. Each nucleotide has an impact factor, which is an integer.
 * Nucleotides A, C, G and T have impact factors of 1, 2, 3 and 4, respectively. You are going to answer several queries
 * of the form: What is the minimal impact factor of nucleotides contained in a particular part of the given DNA sequence?
 * The DNA sequence is given as a non-empty string S = S[0]S[1]...S[N-1] consisting of N characters. There are M queries,
 * which are given in non-empty arrays P and Q, each consisting of M integers. The K-th query (0 ≤ K < M) requires you to
 * find the minimal impact factor of nucleotides contained in the DNA sequence between positions P[K] and Q[K] (inclusive).
 * Write a function: class Solution { public int[] solution(String S, int[] P, int[] Q); } that returns an array consisting
 * of M integers specifying the consecutive answers to all queries.
 *
 * Assumptions: N is an integer within the range [1..100,000]; M is an integer within the range [1..50,000];
 * string S consists only of upper-case English letters A, C, G, T; P[K] ≤ Q[K] for each K.
 *
 * Examples in / out:
 *
 * In: S = "CAGCCTA", P = [2, 5, 0], Q = [4, 5, 6] | out: [2, 4, 1]
 *
 * In: S = "AAAA", P = [0, 1], Q = [1, 3] | out: [1, 1]
 *
 * In: S = "TG", P = [0, 0, 1], Q = [0, 1, 1] | out: [4, 3, 3]
 */
public class GenomicRangeQuery {

    public static void main(String[] args) {
        String s1 = "CAGCCTA";
        System.out.println("Expected [2, 4, 1]:" + Arrays.toString(solution(s1, new int[]{2, 5, 0}, new int[]{4, 5,
                6})));
        String s2 = "AAAA";
        System.out.println("Expected [2, 4, 1]:" + Arrays.toString(solution(s2, new int[]{0, 1}, new int[]{1, 3})));
        String s3 = "TG";
        System.out.println("Expected [2, 4, 1]:" + Arrays.toString(solution(s3, new int[]{0, 0, 1},
                new int[]{0, 0, 1})));
    }

    static int[] solution(String s, int[] p, int[] q) {
        int n = s.length();
        // just for A, C, G
        int[][] prefixSum = new int[3][n + 1];
        // pre-compute all prefix sums for A, C, G
        for (int i = 0; i < n; i++) {
            char chr = s.charAt(i);
            int a = chr == 'A' ? 1 : 0;
            int c = chr == 'C' ? 1 : 0;
            int g = chr == 'G' ? 1 : 0;
            // do the magic
            prefixSum[0][i + 1] = prefixSum[0][i] + a; // A
            prefixSum[1][i + 1] = prefixSum[1][i] + c; // A
            prefixSum[2][i + 1] = prefixSum[2][i] + g; // A
        }

        int m = p.length;
        int[] result = new int[m];
        // resolve all queries
        for (int i = 0; i < m; i++) {
            int start = p[i];
            int end = q[i] + 1;
            if (prefixSum[0][end] - prefixSum[0][start] > 0) {
                // contains A
                result[i] = 1;
            } else if (prefixSum[1][end] - prefixSum[1][start] > 0) {
                // contains C
                result[i] = 2;
            } else if (prefixSum[2][end] - prefixSum[2][start] > 0) {
                // contains G
                result[i] = 3;
            } else {
                // contains T
                result[i] = 4;
            }
        }

        return result;
    }
}
