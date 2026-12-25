package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Comparator;

/**
 * You are given a list of appointments. Each pair [start, end] in intervals is one
 * appointment. Cancel as few appointments as possible so a single person can attend all
 * the remaining ones. Return the number canceled.
 *
 * <p>Times are fixed. You may delete whole appointments only. Two appointments conflict
 * if they share a positive amount of time. An appointment ending at 3 can be followed by
 * one starting at 3.
 *
 * <p>The input can be unsorted or empty. Each start precedes its end. Identical
 * appointments count separately, so at most one copy can remain.
 *
 * <p>An empty schedule or one with no conflicts requires 0 cancellations.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[1, 10], [2, 3], [4, 5]]  →  1
 * </pre>
 * Removing the long interval keeps both shorter ones. Removing either shorter one alone
 * still leaves a conflict.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[1, 2], [1, 2], [2, 3]]  →  1
 * </pre>
 * Only one copy of [1, 2] can remain. It can coexist with [2, 3] because they touch only
 * at time 2.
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
