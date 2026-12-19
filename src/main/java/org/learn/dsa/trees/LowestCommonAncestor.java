package org.learn.dsa.trees;

/**
 * Given two distinct nodes in a binary tree, return their lowest common ancestor. Both input
 * nodes are guaranteed to exist in the tree. A node can be its own ancestor. Return an
 * existing node by identity. Values may repeat.
 *
 * <p><strong>Example</strong>
 * <pre>
 *         3
 *        / \
 *       5   1
 *      / \
 *     6   2
 * </pre>
 * The answer is the deepest node that is an ancestor of both targets. Nodes 6 and 2 have
 * common ancestors 3 and 5. Return node 5 because it is deeper. For 6 and 1, return the root
 * 3.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * first = node 5, second = node 2  →  node 5
 * </pre>
 * A target can itself be the answer. Compare references when values repeat. In the separate
 * lowestCommonAncestorIfPresent variant, return null if either reference is missing.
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

        if(root == null) return null;
        if(root == first) return first;
        else if(root == second) return second;
        else {
            TreeNode l = lowestCommonAncestor(root.left, first, second);
            TreeNode r = lowestCommonAncestor(root.right, first, second);
            if(l == null) return r;
            else if(r == null) return l;
            else return root;
        }
    }

    /** Returns null if either target is absent. */
    public static TreeNode lowestCommonAncestorIfPresent(TreeNode root, TreeNode first, TreeNode second) {
        Found found = new Found();
        TreeNode candidate = findCandidate(root, first, second, found);
        return found.first && found.second ? candidate : null;
    }

    private static class Found {
        boolean first;
        boolean second;
    }

    private static TreeNode findCandidate(TreeNode root, TreeNode first, TreeNode second, Found found) {
        if (root == null) return null;

        // A matching node may have the other target among its descendants.
        TreeNode left = findCandidate(root.left, first, second, found);
        TreeNode right = findCandidate(root.right, first, second, found);

        if (root == first) found.first = true;
        if (root == second) found.second = true;
        if (root == first || root == second) return root;

        if (left != null && right != null) return root;
        return left != null ? left : right;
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
