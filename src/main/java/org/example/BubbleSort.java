/**
 * Not Found
 */
package org.example;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 2};
        System.out.println("Unsorted array: ");
        System.out.println(Arrays.toString(arr));
        
        arr = myBubbleSort(arr);
        
        System.out.println("Sorted array: ");
        System.out.println(Arrays.toString(arr));
    }

    private static int[] myBubbleSort(int[] arr) {
        for (int i = 0; i < arr.length -1; i++) {
            // iterate over the array
            for (int j = 0; j < arr.length - i - 1; j++) {
                // if the current element is greater than the next element, swap them
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }
        return arr;
    }

    private static int[] bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i -1; j++) {
                if (arr[j] > arr[j + 1]) { // here in this point is included the last element
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    
}
