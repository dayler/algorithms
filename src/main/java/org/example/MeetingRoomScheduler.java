/**
 * LeetCode 253: Meeting Rooms II
 *
 * Description:
 * Given an array of meeting time intervals intervals where intervals[i] = [starti, endi],
 * return the minimum number of conference rooms required.
 *
 * Example 1:
 * Input: intervals = [[0,30],[5,10],[15,20]]
 * Output: 2
 *
 * Example 2:
 * Input: intervals = [[7,10],[2,4]]
 * Output: 1
 */
package org.example;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomScheduler {

    public static void main(String[] args) {
        int[][] intervals1 = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("Example 1: [[0, 30], [5, 10], [15, 20]]");
        System.out.println("Rooms required: " + minMeetingRooms(intervals1)); // Expected: 2

        int[][] intervals2 = {{7, 10}, {2, 4}};
        System.out.println("\nExample 2: [[7, 10], [2, 4]]");
        System.out.println("Rooms required: " + minMeetingRooms(intervals2)); // Expected: 1
    }

    // {{0, 30}, {5, 10}, {15, 20}} always start time < end time
    static int minMeetingRooms(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        // sort list by init time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        // Mon-Heap to track end time
        PriorityQueue<Integer> trackerTimeQueue = new PriorityQueue<>(intervals.length, (a, b) -> Integer.compare(a, b));
        trackerTimeQueue.add(intervals[0][1]); // add first end time
        // begins in one because the first element has already addeded in the queue
        for (int i = 1; i < intervals.length; i++) {
            int currentEndTime = trackerTimeQueue.peek();
            int nextStartTime = intervals[i][0];
            int nextEndTime = intervals[i][1];
            if (currentEndTime <= nextStartTime) {
                // no overlap. we can use the same room.
                trackerTimeQueue.poll();
            } else {
                // rooms averlapped.
            }
            trackerTimeQueue.add(nextEndTime);
        }
        return trackerTimeQueue.size();
    }
}
