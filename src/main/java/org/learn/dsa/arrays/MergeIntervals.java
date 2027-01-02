package org.learn.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Combine the ranges in intervals into a sorted list of disjoint ranges covering exactly
 * the same points. Return each resulting range as [start, end] in increasing order of
 * start.
 *
 * <p>Each endpoint is included. Ranges sharing even one endpoint merge. A range
 * contained entirely in another adds no coverage. Overlap through a chain of ranges also
 * counts.
 *
 * <p>The input may be unsorted or empty. Each pair satisfies start ≤ end, so a range may
 * consist of a single point. Empty input produces no ranges.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[8, 10], [2, 6], [1, 3]]  →  [[1, 6], [8, 10]]
 * </pre>
 * The first two intervals in start-time order cover every point from 1 to 6. The gap
 * before 8 remains.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[1, 3], [3, 5], [4, 7]]  →  [[1, 7]]
 * </pre>
 * The shared endpoint at 3 joins the first two intervals. The third extends the same
 * continuous range to 7.
 */
public class MergeIntervals {
    public static int[][] merge(int[][] intervals) {
        if(intervals.length ==0) return new int[0][0];
        List<int[]> ans = new ArrayList<>();
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int[] prevInterval = Arrays.copyOf(intervals[0],2);
        for(int i=1; i<intervals.length;i++) {
            if(prevInterval[1] >= intervals[i][0]) {
                prevInterval[1] = Math.max(prevInterval[1],intervals[i][1]);
            }
            else{
                ans.add(Arrays.copyOf(prevInterval, 2));
                prevInterval[0] = intervals[i][0];
                prevInterval[1] = intervals[i][1];
            }
        }
        ans.add(Arrays.copyOf(prevInterval, 2));

        int[][] realAns = new int[ans.size()][ans.get(0).length];
        for(int i=0; i< ans.size(); i++) {
                realAns[i] = ans.get(i);

        }
        return realAns;
    }

    public static void main(String[] args) {
        //1,3  2,6  8,10
        check(new int[][]{{8, 10}, {2, 6}, {1, 3}}, new int[][]{{1, 6}, {8, 10}});
        check(new int[][]{{1, 4}, {4, 5}}, new int[][]{{1, 5}});
        check(new int[][]{{2, 3}, {1, 10}, {7, 9}}, new int[][]{{1, 10}});
        check(new int[][]{{5, 6}, {1, 2}, {2, 5}}, new int[][]{{1, 6}});
        check(new int[][]{{-3, -3}, {-1, 0}}, new int[][]{{-3, -3}, {-1, 0}});
        check(new int[][]{}, new int[][]{});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] intervals, int[][] expected) {
        int[][] actual = merge(intervals);
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError("Expected " + Arrays.deepToString(expected)
                    + " but got " + Arrays.deepToString(actual));
        }
    }
}
