package org.learn.dsa.trees;

/**
 * Return whether the binary tree is a valid BST. Every value in a node's left subtree must
 * be smaller, and every value in its right subtree larger. Duplicate values are invalid. An
 * empty tree is valid. Node values are ints.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [5, 1, 7, null, null, 4, 8] in level order  →  false
 * </pre>
 * The 4 is a left child of 7. That local relationship is valid, but 4 also lies in the right
 * subtree of 5, where every value must exceed 5.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [2, 1, 3]  →  true
 * [2, 1, 2]  →  false
 * </pre>
 * Replacing the right child with a second 2 breaks strict ordering. A single node with
 * either extreme int value is valid.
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
