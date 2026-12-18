package org.learn.dsa.trees;

/**
 * Return whether the binary tree is a valid BST. Every value in a node's
 * left subtree must be smaller, and every value in its right subtree larger.
 * Duplicate values are invalid. An empty tree is valid. Node values are ints.
 *
 * Example: [5, 1, 7, null, null, 4, 8] in level order returns false.
 * The value 4 is in the right subtree of 5, so it must be greater than 5
 * even though it is correctly placed to the left of 7.
 */
public class ValidateBinarySearchTree {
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

    public static boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isValidBST(TreeNode root, long min, long max) {
        if (root == null) return true;

        if (root.value >= max || root.value <= min) return false;
        return isValidBST(root.left, min, root.value) && isValidBST(root.right, root.value, max);


    }

    public static void main(String[] args) {
        check(new TreeNode(2, new TreeNode(1), new TreeNode(3)), true);
        check(new TreeNode(5, new TreeNode(1), new TreeNode(7, new TreeNode(4), new TreeNode(8))), false);
        check(new TreeNode(2, new TreeNode(2), null), false);
        check(new TreeNode(Integer.MIN_VALUE, null, new TreeNode(Integer.MAX_VALUE)), true);
        check(null, true);
        System.out.println("All checks passed.");
    }

    private static void check(TreeNode root, boolean expected) {
        if (isValidBST(root) != expected) throw new AssertionError("Expected " + expected);
    }
}
