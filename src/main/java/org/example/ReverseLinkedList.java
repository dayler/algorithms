/**
 * LeetCode 206: Reverse Linked List
 *
 * Description:
 * Given the head of a singly linked list, reverse the list, and return the reversed list.
 *
 * Example 1:
 * Input: head = [1,2,3,4,5]
 * Output: [5,4,3,2,1]
 *
 * Example 2:
 * Input: head = [1,2]
 * Output: [2,1]
 */
package org.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;

public class ReverseLinkedList {

    public static void main(String[] args) {
        //
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
        list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}
