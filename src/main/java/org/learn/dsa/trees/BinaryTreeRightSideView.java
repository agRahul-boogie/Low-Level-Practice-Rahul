package org.learn.dsa.trees;

import java.util.*;

/**
 * <b>Binary Tree Right Side View</b>
 * <p>Imagine looking at the tree from its right side. At each depth only the rightmost node on
 * that level is visible. Return one value per level, starting with the root.
 *
 * <p>The inputs below list nodes level by level. A null marks an absent child.
 * <pre>
 * Tree A [1, 2, 3, null, 5, null, 4]     Tree B [1, 2, 3, 4]
 *           1                                     1
 *          / \                                   / \
 *         2   3                                 2   3
 *          \   \                               /
 *           5   4                             4
 *
 * Return  [1, 3, 4]                     Return  [1, 3, 4]
 * </pre>
 * <p>In A, node 3 hides 2 and node 4 hides 5. In B, node 3 has no children. The only node on the
 * next level is 4, so it is visible even though it belongs to the left subtree.
 *
 * <p>A null root gives an empty list. If the tree has only left children, every node is visible.
 * Aim for O(n) time.
 */
public class BinaryTreeRightSideView {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    // Rahul's BFS visits each level from left to right and records its last node.
    public static List<Integer> rightSideView(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<Integer> ans = new ArrayList<>();
        while (!queue.isEmpty()) {
            int n = queue.size();
            while (n > 0) {
                TreeNode node = queue.poll();
                if (n == 1) {
                    ans.add(node.val);
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
                n--;
            }
        }
        return ans;
    }

    /**
     * ChatGPT's right-first DFS. O(n) time and O(h) recursion space, excluding output.
     * Visiting the right subtree first makes the first node reached at each depth visible.
     * For [1, 2, 3, 4], we see 1 and 3 first. Node 2 is hidden by 3, but its child 4
     * is the first node at depth 2, so we must still explore the left subtree.
     */
    public static List<Integer> rightSideViewDfs(TreeNode root) {
        List<Integer> visible = new ArrayList<>();
        dfs(root, 0, visible);
        return visible;
    }

    private static void dfs(TreeNode node, int depth, List<Integer> visible) {
        if (node == null) return;

        // With depths starting at zero, size is the next depth we have yet to record.
        if (depth == visible.size()) {
            visible.add(node.val);
        }
        dfs(node.right, depth + 1, visible);
        dfs(node.left, depth + 1, visible);
    }

    public static void main(String[] args) {
        check(tree(1, 2, 3, null, 5, null, 4), List.of(1, 3, 4));
        check(tree(1, 2, 3, 4), List.of(1, 3, 4));
        check(tree(), List.of());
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

    private static void check(TreeNode root, List<Integer> expected) {
        verify("rightSideView", expected, rightSideView(root));
        verify("rightSideViewDfs", expected, rightSideViewDfs(root));
    }

    private static void verify(String method, List<Integer> expected, List<Integer> actual) {
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError(method + " expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
