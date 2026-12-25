package org.learn.dsa.trees;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;
import java.util.Stack;

/**
 * <b>Kth Smallest in a Binary Search Tree</b>
 * <p>Return the value that would occupy position k if all node values were written in increasing
 * order. Count from 1, so k = 1 asks for the minimum. Return the value itself.
 *
 * <p>Every value in a node's left subtree is smaller than that node. Every value in its right
 * subtree is larger. Values are distinct and k is between 1 and the number of nodes.
 * <pre>
 * Input tree [3, 1, 4, null, 2]      k = 2
 *           3
 *          / \
 *         1   4
 *          \
 *           2
 *
 * Rank      1  2  3  4
 * Value     1  2  3  4
 * Return    2
 * </pre>
 * <p>The input lists nodes level by level, with null for a missing child. The second entry in
 * that drawing is 1, but the second smallest value is 2. For the same tree, k = 4 gives 4.
 *
 * <p>For a tree of height h, aim for O(h + k) time and O(h) extra space.
 */
public class KthSmallestInBST {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    // Rahul's iterative inorder traversal counts visits before popping the node.
    public static int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = root;
        int count = 0;
        while(true) {
            if(node != null) {
                stack.push(node);
                node = node.left;
            }
            else {
                count++;
                if(stack.isEmpty() || count ==k) break;

                node = stack.pop();
                node = node.right;

            }
        }
        return stack.pop().val;
    }

    /**
     * ChatGPT's iterative inorder traversal. O(h + k) time and O(h) stack space.
     * In a BST, visiting left subtree, node, then right subtree gives increasing order.
     * Each pop visits one value, so k counts how many visits remain.
     * For values [1, 2, 3, 4] and k = 2, the second pop returns 2 immediately.
     */
    public static int kthSmallestInorder(TreeNode root, int k) {
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;

        while (node != null || !stack.isEmpty()) {
            // Save ancestors until we reach the smallest unvisited value.
            while (node != null) {
                stack.push(node);
                node = node.left;
            }

            node = stack.pop();
            if (--k == 0) {
                return node.val;
            }
            node = node.right;
        }
        throw new IllegalArgumentException("Rank must be between 1 and the number of nodes");
    }

    public static void main(String[] args) {
        check(tree(3, 1, 4, null, 2), 2, 2);
        check(tree(2, 1, 3), 1, 1);
        check(tree(7), 1, 7);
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

    private static void check(TreeNode root, int k, int expected) {
        verify("kthSmallest", expected, kthSmallest(root, k));
        verify("kthSmallestInorder", expected, kthSmallestInorder(root, k));
    }

    private static void verify(String method, int expected, int actual) {
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError(method + " expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
