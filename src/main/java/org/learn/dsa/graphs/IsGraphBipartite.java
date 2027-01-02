package org.learn.dsa.graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

/**
 * Is Graph Bipartite
 *
 * Can you place every vertex of an undirected graph in one of two groups so that every
 * edge connects different groups? Return true if such a division exists.
 *
 * <p>Row i lists the zero-based neighbors of vertex i. Every edge appears in both
 * directions. The graph can have isolated vertices and separate components. The rule must
 * hold in every component.
 *
 * <p><b>Worked example</b>
 * <pre>
 * graph = [[1, 3], [0, 2], [1, 3], [0, 2]]
 * Return  true
 * </pre>
 * The square can be split into groups {0,2} and {1,3}. In a triangle at least two adjacent
 * vertices must share a group.
 *
 * <p><b>Another case</b>
 * <pre>
 * graph = [[1, 2], [0, 2], [0, 1]]
 * Return  false
 * </pre>
 */
public class IsGraphBipartite {
    public static boolean isBipartite(int[][] graph) {
        int[] group = new int[graph.length];
        Arrays.fill(group, -1);
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < graph.length; i++) {
            if(group[i] != -1) continue;
            queue.add(i);
            group[i] = 0;
            while(!queue.isEmpty()) {
                int index = queue.poll();
                int color = group[index] == 0 ? 1: 0;
                for(int neighbour: graph[index]) {
                    if(group[neighbour] == group[index]) {
                        return false;
                    }
                    if(group[neighbour]==-1) {
                        group[neighbour] = color;
                        queue.add(neighbour);
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}, true);
        check(new int[][]{{1, 2}, {0, 2}, {0, 1}}, false);
        check(new int[][]{{}, {2}, {1}}, true);
        // Vertex 0 is isolated, but another component contains an odd cycle.
        check(new int[][]{{}, {2, 3}, {1, 3}, {1, 2}}, false);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] graph, boolean expected) {
        var actual = isBipartite(graph);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
