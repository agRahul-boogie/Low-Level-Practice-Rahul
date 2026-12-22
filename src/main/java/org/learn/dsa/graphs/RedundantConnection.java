package org.learn.dsa.graphs;

import java.util.Arrays;

/**
 * A network originally connected every pair of vertices by exactly one simple path.
 * Someone added one extra undirected edge, then shuffled the list. Return one pair [u,
 * v] that you can remove to restore a tree.
 *
 * <p>Each row of edges connects its two vertices in both directions. A tree must keep
 * every vertex connected and contain no cycle. The extra edge may be anywhere in the
 * list.
 *
 * <p>If several removals work, choose the eligible pair with the greatest input index.
 * Keep the two endpoints in their supplied order. Return the pair itself.
 *
 * <p>There are n distinct edges and n vertices labeled 1 through n. No edge connects a
 * vertex to itself.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[1, 2], [1, 3], [2, 3]]  →  [2, 3]
 * </pre>
 * Removing any edge from this triangle gives a connected graph with no cycle. The last
 * qualifying pair wins.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[1, 2], [2, 3], [1, 3], [3, 4]]  →  [1, 3]
 * </pre>
 * Removing the final pair would isolate vertex 4. The latest eligible edge is the third
 * one.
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
