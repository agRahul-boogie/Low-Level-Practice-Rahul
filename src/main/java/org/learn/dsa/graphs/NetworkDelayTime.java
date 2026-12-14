package org.learn.dsa.graphs;

import java.util.*;

/**
 * A signal starts at source in a directed graph with n nodes labeled 1 through n.
 * Each edge [from, to, travelTime] has an integer travel time from 0 to 100.
 * Assume 1 <= n <= 100. Return the first time all nodes have received the
 * signal, or -1 if some node is unreachable.
 *
 * Example: edges = [[2, 1, 1], [2, 3, 1], [3, 4, 1]], n = 4, source = 2
 * returns 2 because the signal reaches node 4 at time 2.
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
