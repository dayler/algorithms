package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {
        int[][] input1 = {{1, 3},{15, 18}, {2, 6}, {8, 10}};
        int[][] result1 = merge(input1);
        System.out.println(Arrays.deepToString(result1));
        int[][] input2 = {{1, 4},{4, 5}};
        int[][] result2 = merge(input2);
        System.out.println(Arrays.deepToString(result2));

    }

    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return intervals;
        }
        // Sort array by star time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); // O(n log(n))
        List<int[]> mergedList = new ArrayList<>();
        // first array element as base
        int[] current = intervals[0];
        mergedList.add(current);
        // Iterate on the array
        for (int[] interval : intervals) { // O(n)
            int currentEnd = current[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];
            if (currentEnd >= nextStart) {
                // has superposition
                current[1] = nextEnd;
            }  else {
                // No superposition, just add interval into merged list
                mergedList.add(interval);
                current = interval;
            }
        }

        return mergedList.toArray(new int[mergedList.size()][]);
    }
}
