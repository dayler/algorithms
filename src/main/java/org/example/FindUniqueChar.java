/**
 * LeetCode 387: First Unique Character in a String
 *
 * Description:
 * Given a string s, find the first non-repeating character in it and return its index.
 * If it does not exist, return -1.
 *
 * Example 1:
 * Input: s = "leetcode"
 * Output: 0
 *
 * Example 2:
 * Input: s = "loveleetcode"
 * Output: 2
 */
package org.example;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Write a method findFirstUniqueChar(String input) that returns the first character that does not repeat in the string.
 * If all characters repeat, return an underscore _. Do not use Streams.
 * Example1:
 *  aabbcde
 *  returns 'c'
 *
 *  Example 2:
 *   abccdde
 *   returns 'a'
 *
 *   Example 3:
 *    aabbcc
 *    returns '_'
 */
public class FindUniqueChar {

    public static void main(String[] args) {
        System.out.println("Expected: c -> input: aabbcde -> result: " + findUniqueWithMap("aabbcde")); //
        // Output: c
        System.out.println("Expected: s -> input: abccdde -> result: " + findUniqueWithMap("abccdde")); //
        // Output: a
        System.out.println("Expected: _ -> input: aabbcc -> result: " + findUniqueWithMap("aabbcc"));  //
        // Output: _
        System.out.println("============================================================================");
        //
        System.out.println("Expected: c -> input: aabbcde -> result: " + findUniqueWithArrays("aabbcde")); //
        // Output: c
        System.out.println("Expected: s -> input: abccdde -> result: " + findUniqueWithArrays("abccdde")); //
        // Output: a
        System.out.println("Expected: _ -> input: aabbcc -> result: " + findUniqueWithArrays("aabbcc"));  //
        // Output: _
    }

    public static char findUniqueWithArrays(String str) {
        if (str == null || str.length() == 0) {
            return '_';
        }
        // Define a char array with 256, ASCII code length
        int[]charCount = new int[256];
        // Iterate over array to count all occurrences
        for (int i = 0; i < str.length(); i++) {
            charCount[str.charAt(i)]++;
        }
        // Find first occurrence
        for (int i =0; i < str.length(); i++) {
            if (charCount[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }
        return '_';
    }

    public static char findUniqueWithMap(String str) {
        if (str == null || str.length() == 0) {
            return '_';
        }
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < str.length(); i++) {
            int currentCount = map.getOrDefault(str.charAt(i), 0) + 1;
            map.put(str.charAt(i), currentCount);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return '_';
    }
}
