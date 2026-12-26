package org.learn.dsa.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Insert Interval
 *
 * Insert a new closed interval into a list of closed intervals already sorted by start
 * with no overlap. Return the updated list in increasing order of start.
 *
 * <p>Each row is [start,end] with start ≤ end. Merge ranges sharing an endpoint or any
 * interior point. The new range may connect multiple old ranges. Empty input is allowed.
 *
 * <p><b>Worked example</b>
 * <pre>
 * intervals = [[1, 2], [5, 7], [9, 10]]
 * newInterval = [2, 5]
 * Return  [[1, 7], [9, 10]]
 * </pre>
 * The new interval [2,5] touches [1,2] and [5,7]. Together they cover [1,7]. The gap
 * before 9 remains.
 *
 * <p><b>Another case</b>
 * <pre>
 * intervals = []
 * newInterval = [4, 6]
 * Return  [[4, 6]]
 * </pre>
 */
public class InsertInterval {
    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ans = new ArrayList<>();
        int i=0;
        while(i<intervals.length && intervals[i][1] < newInterval[0]) {
            ans.add(intervals[i]);
            i++;
        }
        while(i<intervals.length && newInterval[1] >= intervals[i][0]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;

        }
        ans.add(newInterval);
        while(i<intervals.length) {
            ans.add(intervals[i]);
            i++;
        }
        int[][] ansArray  = new int[ans.size()][2];
        for(int j=0; j<ans.size(); j++) {
            ansArray[j] = ans.get(j);
        }
        return ansArray;
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {5, 7}, {9, 10}}, new int[]{2, 5}, new int[][]{{1, 7}, {9, 10}});
        check(new int[][]{}, new int[]{4, 6}, new int[][]{{4, 6}});
        check(new int[][]{{1, 9}}, new int[]{2, 4}, new int[][]{{1, 9}});
        // Disjoint insertions before, between and after existing intervals.
        check(new int[][]{{1, 2}, {6, 9}}, new int[]{3, 5}, new int[][]{{1, 2}, {3, 5}, {6, 9}});
        check(new int[][]{{5, 7}}, new int[]{1, 2}, new int[][]{{1, 2}, {5, 7}});
        check(new int[][]{{1, 2}}, new int[]{5, 7}, new int[][]{{1, 2}, {5, 7}});
        // Touch one endpoint, cover multiple intervals, or insert a single point.
        check(new int[][]{{3, 6}, {8, 9}}, new int[]{1, 3}, new int[][]{{1, 6}, {8, 9}});
        check(new int[][]{{2, 3}, {5, 6}}, new int[]{1, 8}, new int[][]{{1, 8}});
        check(new int[][]{{1, 2}, {4, 5}}, new int[]{3, 3}, new int[][]{{1, 2}, {3, 3}, {4, 5}});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] intervals, int[] newInterval, int[][] expected) {
        var actual = insert(intervals, newInterval);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
