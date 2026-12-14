package org.learn.dsa.graphs;

import java.util.Arrays;

/**
 * An undirected tree on n vertices labeled 1 through n has one extra edge.
 * Each edge is a pair [u, v]. The input contains n distinct edges and no
 * self-loops. Return an edge whose removal restores a tree. If multiple
 * edges qualify, return the one that appears last in the input.
 *
 * Example: [[1, 2], [1, 3], [2, 3]] returns [2, 3].
 */
public class RedundantConnection {
    public static int[] findRedundantConnection(int[][] edges) {
        throw new UnsupportedOperationException("Implement findRedundantConnection");
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {1, 3}, {2, 3}}, new int[]{2, 3});
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}, new int[]{1, 4});
        check(new int[][]{{1, 2}, {3, 4}, {2, 3}, {2, 4}}, new int[]{2, 4});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] edges, int[] expected) {
        String input = Arrays.deepToString(edges);
        int[] actual = findRedundantConnection(edges);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(input + " expected " + Arrays.toString(expected)
                    + " but got " + Arrays.toString(actual));
        }
    }
}
