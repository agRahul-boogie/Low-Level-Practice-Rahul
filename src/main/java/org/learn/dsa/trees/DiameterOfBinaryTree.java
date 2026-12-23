package org.learn.dsa.trees;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;

/**
 * Diameter of Binary Tree
 *
 * Return the largest number of edges on a simple path between any two nodes in a binary
 * tree. A path can travel up and then down and may avoid the root.
 *
 * <p>A path cannot revisit a node. The empty tree and a single node both have diameter
 * zero. Node values are labels only.
 *
 * <p>Tree examples use level order, listing children left to right. null marks a missing
 * child. An empty list represents a null root.
 *
 * <p><b>Worked example</b>
 * <pre>
 * root = [1, 2, 3, 4, 5]
 * Return  3
 * </pre>
 * The path 4 → 2 → 1 → 3 visits four nodes and uses three edges. Starting at 5 instead
 * also works.
 *
 * <p><b>Another case</b>
 * <pre>
 * root = [1]
 * Return  0
 * </pre>
 */
public class DiameterOfBinaryTree {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        int[] max = new int[1];
        diameterOfBinaryTree(root, max);
        return max[0];
    }

    public static int diameterOfBinaryTree(TreeNode root, int[] max) {
        if(root == null) return 0;

        int l = diameterOfBinaryTree(root.left, max);
        int r = diameterOfBinaryTree(root.right, max);

        max[0] = Math.max(l+r, max[0]);
        return 1 + Math.max(l,r);
    }

        public static void main(String[] args) {
        check(tree(1, 2, 3, 4, 5), 3);
        check(tree(1), 0);
        check(tree(), 0);
        check(tree(1, 2, null, 3, 4, 5, null, null, 6), 4);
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
        var actual = diameterOfBinaryTree(root);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
