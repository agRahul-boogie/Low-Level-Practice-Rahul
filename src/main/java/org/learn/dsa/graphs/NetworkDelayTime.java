package org.learn.dsa.graphs;

import java.util.*;

/**
 * At time 0, source sends a signal through a network of n nodes labeled 1 through n.
 * Return the earliest time by which every node has received it.
 *
 * <p>Each entry [from, to, travelTime] in edges allows travel only from the first node
 * to the second. A node forwards the signal immediately on all outgoing links. If
 * several routes reach it, the earliest arrival counts.
 *
 * <p>Return -1 if even one node is unreachable. With only the source, return 0. There
 * are 1 to 100 nodes and integer travel times range from 0 to 100.
 *
 * <p><b>Worked example</b>
 * <pre>
 * edges = [[2, 1, 1], [2, 3, 1], [3, 4, 1]], n = 4, source = 2  →  2
 * </pre>
 * The source has the signal at time 0. Nodes 1 and 3 receive it at time 1, then node 4
 * at time 2. Transmissions can happen in parallel.
 *
 * <p><b>Another case</b>
 * <pre>
 * edges = [[1, 2, 3]], n = 2, source = 2  →  -1
 * </pre>
 * The edge only carries a signal from 1 to 2. Starting at 2 leaves node 1 unreachable.
 */

public class NetworkDelayTime {

    public static class Node{
        int node;
        int time;

        public Node(int node, int time) {
            this.node = node;
            this.time = time;
        }

    }
    public static int networkDelayTime(int[][] edges, int n, int source) {
        List<List<Node>> adjList = new ArrayList<>();
        for(int i=0; i<n+1; i++) {
            adjList.add(new ArrayList<>());
        }
        for(int i=0; i<edges.length; i++) {
            adjList.get(edges[i][0]).add(new Node(edges[i][1],edges[i][2]));
        }

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a.time));
        queue.add(new Node(source, 0));

        int[] timer= new int[n+1];
        Arrays.fill(timer, Integer.MAX_VALUE);
        timer[source] =0;
        while(!queue.isEmpty()) {
            Node curr = queue.poll();
            if(curr.time > timer[curr.node]) continue;
            for(Node next: adjList.get(curr.node)) {
               if(curr.time + next.time < timer[next.node]) {
                   timer[next.node] = curr.time + next.time;
                   queue.add(new Node(next.node, curr.time + next.time));
               }
            }
        }
        int time = 0;
        for(int i=1; i<n+1; i++) {
            if(timer[i] == Integer.MAX_VALUE) return -1;
            time = Math.max(time, timer[i]);
        }
        return time;
    }



        public static void main(String[] args) {
        //check(new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2, 2);
        //check(new int[][]{{1, 2, 1}}, 2, 2, -1);
        check(new int[][]{{1, 2, 10}, {1, 3, 1}, {3, 2, 1}, {2, 4, 1}}, 4, 1, 3);
        check(new int[][]{{1, 2, 0}, {2, 1, 0}}, 2, 1, 0);
        check(new int[][]{}, 1, 1, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] edges, int n, int source, int expected) {
        int actual = networkDelayTime(edges, n, source);
        if (expected != actual) {
            throw new AssertionError(Arrays.deepToString(edges) + ", n=" + n + ", source=" + source
                    + " expected " + expected + " but got " + actual);
        }
    }
}
