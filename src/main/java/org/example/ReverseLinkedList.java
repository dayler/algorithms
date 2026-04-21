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
