package org.learn.dsa.dp;

/**
 * Return the minimum sum along a path from the top-left to the bottom-right of a non-empty
 * rectangular grid, including both endpoints. Move only right or down. The grid has at most
 * 200 rows and columns and values from 0 to 200.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [[1, 3, 1],
 *  [1, 5, 1],
 *  [4, 2, 1]]  →  7
 * </pre>
 * Moving right twice and down twice visits 1, 3, 1, 1 and 1. Return their sum, including the
 * starting cell.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [[6]]  →  6
 * </pre>
 * The only cell is both the start and destination. Count its cost once.
 */
public class MinimumPathSum {
    public static int minPathSum(int[][] grid) {
        throw new UnsupportedOperationException("Implement minPathSum");
    }

    public static void main(String[] args) {
        check(new int[][]{{1,3,1},{1,5,1},{4,2,1}}, 7);
        check(new int[][]{{1,2},{1,1}}, 3);
        check(new int[][]{{0}}, 0);
        check(new int[][]{{1,2,3}}, 6);
        check(new int[][]{{1},{2},{3}}, 6);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] grid, int expected) {
        int actual = minPathSum(grid);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{grid});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
