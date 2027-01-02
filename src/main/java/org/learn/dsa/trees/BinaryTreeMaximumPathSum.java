package org.learn.dsa.trees;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;

/**
 * Binary Tree Maximum Path Sum
 *
 * Find the largest possible sum of node values along a nonempty simple path in a binary
 * tree. Return the sum.
 *
 * <p>Consecutive nodes must share an edge. A path may start and stop anywhere and cannot
 * visit a node twice. A single node is valid. The tree is nonempty and sums fit in an int.
 *
 * <p>Tree examples use level order, listing children left to right. null marks a missing
 * child. An empty list represents a null root.
 *
 * <p><b>Worked example</b>
 * <pre>
 * root = [-10, 9, 20, null, null, 15, 7]
 * Return  42
 * </pre>
 * The best path is 15 → 20 → 7, totaling 42. Including the root would reduce the sum and
 * would require dropping one of those branches.
 *
 * <p><b>Another case</b>
 * <pre>
 * root = [-3]
 * Return  -3
 * </pre>
 */
public class BinaryTreeMaximumPathSum {
    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    // Visit each node once in O(n) time, using O(h) recursion space.
    public static int maxPathSum(TreeNode root) {
        // A path must contain a node. Starting at zero would fail on an all-negative tree.
        int[] best = {Integer.MIN_VALUE};
        maxGain(root, best);
        return best[0];
    }

    private static int maxGain(TreeNode node, int[] best) {
        if (node == null) return 0;

        // We can stop at this node instead of extending into a negative branch.
        int left = Math.max(0, maxGain(node.left, best));
        int right = Math.max(0, maxGain(node.right, best));

        // A complete path can turn here. With children 15 and 7, node 20
        // gives a candidate of 15 + 20 + 7 = 42.
        best[0] = Math.max(best[0], left + node.val + right);

        // Extending to the parent uses one edge, leaving room for just one child.
        // Return 20 + 15 = 35 in the example. Taking both children would fork the path.
        return node.val + Math.max(left, right);
    }

    public static void main(String[] args) {
        check(tree(-10, 9, 20, null, null, 15, 7), 42);
        check(tree(-3), -3);
        check(tree(1, 2, 3), 6);
        check(tree(-5, -2, -8), -2);
        System.out.println("All checks passed.");
    }

    private static TreeNode tree(Integer... values) {
        if (values.length == 0) return null;
        TreeNode root = new TreeNode(values[0]);
        var queue = new ArrayDeque<TreeNode>();
        queue.add(root);
        int i = 1;
        while (i < values.length) {
            TreeNode parent = queue.remove();
            if (values[i] != null) queue.add(parent.left = new TreeNode(values[i]));
            i++;
            if (i < values.length && values[i] != null) queue.add(parent.right = new TreeNode(values[i]));
            i++;
        }
        return root;
    }

    private static void check(TreeNode root, int expected) {
        var actual = maxPathSum(root);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
