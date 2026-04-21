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
