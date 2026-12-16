package org.learn.dsa.trees;

/**
 * Given two distinct nodes in a binary tree, return their lowest common
 * ancestor. Both input nodes are guaranteed to exist in the tree. A node can
 * be its own ancestor. Return an existing node by identity. Values may repeat.
 *
 * Example: [3, 5, 1, 6, 2] in level order has root 3, with children 5 and 1.
 * The nodes 6 and 2 are children of 5, so their lowest common ancestor is 5.
 * For nodes 5 and 2, the answer is also 5.
 */
public class LowestCommonAncestor {
    public static class TreeNode {
        public final int value;
        public final TreeNode left;
        public final TreeNode right;

        public TreeNode(int value) {
            this(value, null, null);
        }

        public TreeNode(int value, TreeNode left, TreeNode right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode first, TreeNode second) {
        throw new UnsupportedOperationException("Implement lowestCommonAncestor");
    }

    public static void main(String[] args) {
        var innerLeft = new TreeNode(4);
        var innerRight = new TreeNode(6);
        var left = new TreeNode(7, innerLeft, innerRight);
        var right = new TreeNode(7);
        var root = new TreeNode(3, left, right);
        check(root, left, right, root);
        check(root, innerLeft, innerRight, left);
        check(root, left, innerRight, left);
        check(root, root, right, root);
        System.out.println("All checks passed.");
    }

    private static void check(TreeNode root, TreeNode a, TreeNode b, TreeNode expected) {
        if (lowestCommonAncestor(root, a, b) != expected) {
            throw new AssertionError("Expected the existing node with value " + expected.value);
        }
    }
}
