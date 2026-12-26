package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Each row [start, end] of meetings describes a meeting that must run at its scheduled
 * time. Return the smallest number of rooms that can accommodate every meeting.
 *
 * <p>A meeting occupies one room for its entire duration. Meetings running at the same
 * time require separate rooms. A room becomes available exactly at its end time. You may
 * reuse it immediately.
 *
 * <p>Each start precedes its end. Meetings can be unsorted, repeated or absent. Return 0
 * for an empty schedule.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[0, 30], [5, 10], [15, 20]]  →  2
 * </pre>
 * The long meeting occupies one room throughout. The two shorter meetings can share a
 * second room.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[1, 3], [1, 3], [3, 4]]  →  2
 * </pre>
 * Both copies need rooms simultaneously. Either room can host the last meeting at time
 * 3. An empty schedule needs no rooms.
 */
public class MeetingRoomsII {
    public static int minMeetingRooms(int[][] meetings) {
        if(meetings.length ==0) {
            return 0;
        }
        Arrays.sort(meetings, Comparator.comparingInt(value -> value[0]));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(meetings[0][1]);
        int count=1;
        for(int i=1; i<meetings.length; i++) {
            if(meetings[i][0] >= minHeap.peek()) {
                minHeap.poll();
            }
            minHeap.offer(meetings[i][1]);

        }
        return minHeap.size();
    }

    public static void main(String[] args) {
        check(new int[][]{{15, 20}, {0, 30}, {5, 10}}, 2);
        check(new int[][]{{0, 30}, {5, 25}, {10, 20}}, 3);
        check(new int[][]{{5, 10}, {0, 5}, {10, 11}}, 1);
        check(new int[][]{{1, 4}, {1, 4}, {4, 6}}, 2);
        check(new int[][]{{1, 4}, {2, 3}, {10, 11}, {10, 12}, {10, 13}}, 3);
        check(new int[][]{{4, 7}}, 1);
        check(new int[][]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] meetings, int expected) {
        String input = Arrays.deepToString(meetings);
        int actual = minMeetingRooms(meetings);
        if (actual != expected) {
            throw new AssertionError(input + " expected " + expected + " rooms but got " + actual);
        }
    }
}
