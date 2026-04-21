/**
 * LeetCode 20: Valid Parentheses
 *
 * Description:
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid.
 *
 * An input string is valid if:
 * 1. Open brackets must be closed by the same type of brackets.
 * 2. Open brackets must be closed in the correct order.
 * 3. Every close bracket has a corresponding open bracket of the same type.
 *
 * Example 1:
 * Input: s = "()[]{}"
 * Output: true
 *
 * Example 2:
 * Input: s = "(]"
 * Output: false
 */
package org.example;

import java.util.Stack;

public class ValidParentheses {

    public static void main(String[] args) {
        String example1 = "{[()()]}";
        System.out.println("true:" + isValid(example1));
        String example2 = "(]";
        System.out.println("false:" + isValid(example2));
        String example3 = "{[()()]}{(]}";
        System.out.println("false:" + isValid(example3));
    }

    static boolean isValid(String str) {
        // (', ')', '{', '}', '[' y ']'
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            if (current == '(') {
                stack.push(')');
                continue;
            }
            if (current == '[') {
                stack.push(']');
                continue;
            }
            if (current == '{') {
                stack.push('}');
                continue;
            }
            if (stack.isEmpty() || current != stack.pop()) {
                // not all parenthesis has closed
                return false;
            }
        }
        return stack.isEmpty();
    }
}
