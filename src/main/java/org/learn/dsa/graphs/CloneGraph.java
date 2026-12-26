package org.learn.dsa.graphs;

import java.util.*;

/**
 * Clone Graph
 *
 * Return a deep copy of the connected undirected graph reachable from node. Each node has
 * an integer label and a list of neighbors.
 *
 * <p>In the examples row i lists the labels adjacent to vertex i + 1. Labels run from 1 to
 * n. The starting vertex is 1, or null for the empty graph. Preserve all edges and share
 * no nodes with the original. Neighbor order is irrelevant.
 *
 * <p><b>Worked example</b>
 * <pre>
 * node = [[2, 3], [1, 3], [1, 2]]
 * Return  [[2, 3], [1, 3], [1, 2]]
 * </pre>
 * The three vertices form a triangle. Following any edge back around the triangle must
 * return to the same copied vertex. Do not create a separate copy for each visit.
 *
 * <p><b>Another case</b>
 * <pre>
 * node = [[]]
 * Return  [[]]
 * </pre>
 */
public class CloneGraph {

    public static class Node {
        public int val;
        public List<Node> neighbors = new ArrayList<>();

        public Node(int val) {
            this.val = val;
        }
    }

    public static Node cloneGraph(Node root) {
        if(root == null) return null;
        Map<Node, Node> map = new HashMap<>();
        return cloneNode(root, map);
    }

    public static Node cloneNode(Node root, Map<Node, Node> map) {
        if(map.containsKey(root)) {
            return map.get(root);
        }
        Node node = new Node(root.val);
        List<Node> copyNeighbors = new ArrayList<>();
        node.neighbors = copyNeighbors;
        map.put(root, node);
        for(Node neighbor: root.neighbors) {
            copyNeighbors.add(cloneNode(neighbor, map));
        }
        return node;
    }


    public static void main(String[] args) {
        check(new int[][]{{2, 3}, {1, 3}, {1, 2}});
        check(new int[][]{{}});
        check(new int[][]{});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] edges) {
        Node[] original = new Node[edges.length];
        for (int i = 0; i < edges.length; i++) original[i] = new Node(i + 1);
        for (int i = 0; i < edges.length; i++)
            for (int label : edges[i]) original[i].neighbors.add(original[label - 1]);
        Node result = cloneGraph(edges.length == 0 ? null : original[0]);
        if (edges.length == 0 && result == null) return;
        if (result == null || result.val != 1) throw new AssertionError("Wrong start");
        var queue = new ArrayDeque<Node>();
        var seen = new HashMap<Integer, Node>();
        queue.add(result);
        while (!queue.isEmpty()) {
            Node current = queue.remove();
            Node prior = seen.putIfAbsent(current.val, current);
            if (prior != null && prior != current) throw new AssertionError("Repeated copy");
            if (prior != null) continue;
            if (Arrays.asList(original).contains(current)) throw new AssertionError("Shared original");
            int[] actual = current.neighbors.stream().mapToInt(n -> n.val).sorted().toArray();
            if (!Arrays.equals(actual, edges[current.val - 1])) throw new AssertionError("Wrong neighbors");
            queue.addAll(current.neighbors);
        }
        if (seen.size() != edges.length) throw new AssertionError("Wrong node count");
    }
}
