package org.learn.dsa.trees;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Serialize and Deserialize Binary Tree
 *
 * Implement serialize(root) to encode a binary tree into a string and deserialize(data) to
 * rebuild a tree with exactly the same structure and values. Choose your own encoding.
 *
 * <p>The decoder must work on a fresh instance using only the string. No shared state.
 * Negative and repeated values are allowed. The checks display the tree before and after
 * the round trip. The actual string format is up to you.
 *
 * <p>Tree examples use level order, listing children left to right. null marks a missing
 * child. An empty list represents a null root.
 *
 * <p><b>Worked example</b>
 * <pre>
 * root = [1, null, 2, 3]
 * After decoding  [1, null, 2, 3]
 * </pre>
 * The missing left child of the root must stay absent. Recording only the values in order
 * would lose which side each child belongs to.
 *
 * <p><b>Another case</b>
 * <pre>
 * root = []
 * After decoding  []
 * </pre>
 */
public class SerializeDeserializeBinaryTree {
    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Write the root once. Then each real parent contributes exactly two tokens
     * in BFS order, left child first. A # reserves the position of a missing child.
     * For a root 1 with only a right child 2, the string is "1,#,2,#,#,".
     * Moving 2 to the left changes it to "1,2,#,#,#,".
     * Both methods take O(n) time and O(n) space for n integer-valued nodes.
     */
    public static String serialize(TreeNode root) {
        if (root == null) return "";

        StringBuilder data = new StringBuilder();
        data.append(root.val).append(',');
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode parent = queue.remove();
            appendChild(parent.left, data, queue);
            appendChild(parent.right, data, queue);
        }
        return data.toString();
    }

    private static void appendChild(TreeNode child, StringBuilder data, Queue<TreeNode> queue) {
        if (child == null) {
            data.append("#,");
            return;
        }
        data.append(child.val).append(',');
        queue.add(child);
    }

    public static TreeNode deserialize(String data) {
        if (data.isEmpty()) return null;

        // Split once and advance an index. Deleting each token from the front
        // would repeatedly shift the rest of the string and take quadratic time.
        String[] tokens = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        int index = 1;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        // Both queues visit real parents in the same order. Each parent consumes
        // two tokens, even for a leaf. A # consumes a slot and creates no work.
        while (!queue.isEmpty()) {
            TreeNode parent = queue.remove();
            parent.left = readChild(tokens[index++], queue);
            parent.right = readChild(tokens[index++], queue);
        }
        return root;
    }

    private static TreeNode readChild(String token, Queue<TreeNode> queue) {
        if ("#".equals(token)) return null;
        TreeNode child = new TreeNode(Integer.parseInt(token));
        queue.add(child);
        return child;
    }

    public static void main(String[] args) {
        check(tree(1, null, 2, 3), tree(1, null, 2, 3));
        check(tree(), tree());
        check(tree(-1, 2, 2, null, 3), tree(-1, 2, 2, null, 3));
        check(tree(1, 2), tree(1, 2));
        check(tree(1, null, 2), tree(1, null, 2));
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

    private static boolean same(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && same(a.left, b.left) && same(a.right, b.right);
    }

    private static void check(TreeNode root, TreeNode expected) {
        var actual = deserialize(serialize(root));
        if (!(same(actual, expected))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
