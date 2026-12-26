package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Comparator;

/**
 * <b>Non-overlapping Intervals</b>
 * <p>You have accepted several appointments and can attend only one at a time. Each row [start,
 * end] describes one appointment with a fixed time. Cancel the fewest appointments needed to
 * attend all the remaining ones. Return the number canceled.
 *
 * <p>You may remove a whole appointment. You cannot shorten, move or merge appointments. Two
 * appointments conflict only when they share a positive amount of time. Each start precedes its
 * end.
 * <pre>
 * Input     [[1, 10], [2, 3], [4, 5]]
 * Cancel    [1, 10]
 * Keep      [2, 3] and [4, 5]
 * Return    1
 * </pre>
 * <p>The long appointment conflicts with both short ones. Canceling just one short appointment
 * still leaves a conflict. Canceling the long one removes both conflicts at once.
 *
 * <p>For [[1, 2], [1, 2], [2, 3]], return 1. The two copies conflict, but the remaining
 * appointment ending at 2 can be followed immediately by the one starting at 2.
 *
 * <p>The input can be unsorted. Return 0 for an empty schedule or one without conflicts. Aim for
 * O(n log n) time.
 */
public class NonOverlappingIntervals {
    public static int eraseOverlapIntervals(int[][] intervals) {
        if(intervals.length ==0) return 0;
        Arrays.sort(intervals, Comparator.comparingInt(a->a[1]));
        int[] lastInterval = intervals[0];
        int count=1;
        for(int i=1; i<intervals.length; i++) {
            if(intervals[i][0] >= lastInterval[1]) {
                count++;
                lastInterval = intervals[i];
            }
        }
        return intervals.length-count;
    }

    public static void main(String[] args) {
        check(new int[][]{{4, 5}, {1, 10}, {2, 3}}, 1);
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}, 1);
        check(new int[][]{{1, 2}, {1, 2}, {1, 2}}, 2);
        check(new int[][]{{2, 3}, {1, 2}}, 0);
        check(new int[][]{{-5, -2}, {-3, 0}, {0, 4}}, 1);
        check(new int[][]{{2, 3}}, 0);
        check(new int[][]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] intervals, int expected) {
        String input = Arrays.deepToString(intervals);
        int actual = eraseOverlapIntervals(intervals);
        if (actual != expected) {
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
