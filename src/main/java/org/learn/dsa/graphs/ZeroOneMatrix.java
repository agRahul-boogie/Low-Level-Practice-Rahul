package org.learn.dsa.graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

/**
 * 01 Matrix
 *
 * Given a rectangular matrix of zeros and ones, return a matrix of the same size
 * containing each cell's distance to its closest zero.
 *
 * <p>Each move goes up, down, left or right by one cell and costs 1. You may cross cells
 * of either value. At least one zero exists. A zero has distance 0 to itself.
 *
 * <p><b>Worked example</b>
 * <pre>
 * mat = [[0, 0, 0],
 *       [0, 1, 0],
 *       [1, 1, 1]]
 * Return  [[0, 0, 0],
 *          [0, 1, 0],
 *          [1, 2, 1]]
 * </pre>
 * The bottom middle cell needs two moves to reach a zero. A diagonal step would be shorter
 * but is forbidden.
 *
 * <p><b>Another case</b>
 * <pre>
 * mat = [[1, 1, 0]]
 * Return  [[2, 1, 0]]
 * </pre>
 */
public class ZeroOneMatrix {
    public record Triplet(int i, int j, int d) {

    }

    public static int[][] updateMatrix(int[][] mat) {
        int totalRows = mat.length;
        int totalColums = mat[0].length;
        int[][] ans = new int[totalRows][totalColums];
        boolean[][] vis = new boolean[totalRows][totalColums];
        Queue<Triplet> queue = new LinkedList<>();
        for(int i = 0; i< totalRows; i++) {
            for(int j = 0; j< totalColums; j++) {
                if(mat[i][j] ==0) {
                    vis[i][j] = true;
                    queue.add(new Triplet(i, j, 0));
                }
            }
        }
        int[] r = {1,-1,0,0};
        int[] c = {0,0,1,-1};
        while(!queue.isEmpty()) {
            Triplet triplet = queue.poll();
            for(int i=0; i<4; i++) {
                int row = r[i] + triplet.i;
                int col = c[i] + triplet.j;
                if(checkBound(row, col, totalRows, totalColums) &&  !vis[row][col] ){
                    vis[row][col] = true;
                    ans[row][col] = triplet.d + 1;
                    queue.add(new Triplet(row, col, triplet.d+1));
                }
            }
        }
        return ans;
    }
    public static boolean checkBound(int i, int j, int r, int c) {
        if(i>=0 && i<r && j>=0 && j<c) return true;
        return false;
    }

    public static void main(String[] args) {
        check(new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}, new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 2, 1}});
        check(new int[][]{{1, 1, 0}}, new int[][]{{2, 1, 0}});
        check(new int[][]{{0}}, new int[][]{{0}});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] mat, int[][] expected) {
        var actual = updateMatrix(mat);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
