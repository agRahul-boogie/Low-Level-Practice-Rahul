package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Return the minimum number of intervals to remove so the remaining intervals
 * do not overlap. Each interval has start < end. Intervals that only share an
 * endpoint do not overlap. The input can be empty and may contain duplicates.
 *
 * Example: [[1, 10], [2, 3], [4, 5]] returns 1. Remove [1, 10] to keep
 * the two shorter intervals. [[1, 2], [2, 3]] returns 0.
 */
public class NonOverlappingIntervals {
    public static int eraseOverlapIntervals(int[][] intervals) {

        throw new UnsupportedOperationException("Implement eraseOverlapIntervals");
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
