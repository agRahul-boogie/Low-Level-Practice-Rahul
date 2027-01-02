package org.learn.dsa.trees;

import java.util.*;

/**
 * Binary Tree Level Order Traversal
 *
 * Return a list of levels of a binary tree. The outer list runs from the root downward.
 * Each inner list contains the values at that depth from left to right.
 *
 * <p>Skip absent children. Keep repeated values and do not insert placeholders in the
 * result. An empty tree returns an empty list.
 *
 * <p>Tree examples use level order, listing children left to right. null marks a missing
 * child. An empty list represents a null root.
 *
 * <p><b>Worked example</b>
 * <pre>
 * root = [3, 9, 20, null, null, 15, 7]
 * Return  [[3], [9, 20], [15, 7]]
 * </pre>
 * At depth one the two nodes are 9 and 20. The only children on the next level are 15 and
 * 7 under node 20.
 *
 * <p><b>Another case</b>
 * <pre>
 * root = []
 * Return  []
 * </pre>
 */
public class BinaryTreeLevelOrder {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        if(root != null)
            queue.add(root);
        List<List<Integer>> ans = new ArrayList<>();
        while(!queue.isEmpty()) {
            int n = queue.size();
            List<Integer> level = new ArrayList<>();
            ans.add(level);
            while(n>0) {
                n--;
                TreeNode node = queue.poll();
                level.add(node.val);
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        check(tree(3, 9, 20, null, null, 15, 7), List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        check(tree(), List.of());
        check(tree(1, null, 2, 3), List.of(List.of(1), List.of(2), List.of(3)));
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

    private static void check(TreeNode root, List<List<Integer>> expected) {
        var actual = levelOrder(root);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
