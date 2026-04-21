/**
 * Not Found
 */
package org.example;

import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }

    public int solution(int[] A) {
        // Short array.
        Arrays.sort(A);
        boolean[] present = new boolean[A.length + 1];
        // marck all positive numbers
        for (int i = 0; i < A.length; i++) {
            if (A[i] > 0 && A[i] > A.length) {
                present[A[i]] = true;
            }
        }
        // find missing
        for (int i = 0; i <= A.length; i++) {
            if (!present[i]) {
                return i;
            }
        }
        // return next
        return A.length + 1;
    }
}
