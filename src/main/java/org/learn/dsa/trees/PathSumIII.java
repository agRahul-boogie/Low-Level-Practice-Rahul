package org.learn.dsa.trees;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * <b>Path Sum III</b>
 * <p>Return the number of nonempty downward paths whose values add up to target. A path may begin
 * at any node and stop at any descendant, including the starting node itself. Every step must go
 * directly from a parent to one child. You cannot skip nodes, travel upward or switch branches.
 *
 * <p>Different starting or ending nodes count as different paths, even if their values match.
 * Paths may share nodes.
 * <pre>
 * target = 8
 *               10
 *              /  \
 *             5   -3
 *            / \    \
 *           3   2    11
 *          / \   \
 *         3  -2   1
 *
 * Count these three paths      5 → 3      5 → 2 → 1      -3 → 11
 * Return                       3
 * </pre>
 * <p>The first two paths share 5. The first ends before a leaf. The path 3 → 5 also sums to 8 but
 * travels upward, so it does not add another match.
 *
 * <p>For a root 0 with two children both valued 0 and target 0, return 5. Count three single
 * nodes and two parent-child paths. An empty tree gives 0.
 *
 * <p>There are at most 1,000 nodes with absolute values up to one billion. Intermediate sums can
 * exceed int. Aim for O(n) expected time.
 */
public class PathSumIII {
    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    // Expected O(n) time and O(h) space for the current root-to-node path.
    public static int pathSum(TreeNode root, int target) {
        Map<Long, Integer> frequencies = new HashMap<>();
        // The empty prefix lets a matching path start at the root.
        frequencies.put(0L, 1);
        return dfs(root, frequencies, 0L, target);
    }

    private static int dfs(TreeNode node, Map<Long, Integer> frequencies, long runningSum, int target) {
        if (node == null) return 0;

        // On 10 → 5 → 3, the sum is 18. For target 8, a previous sum of 10
        // identifies the path 5 → 3. Repeated prefixes give distinct starting points.
        runningSum += node.val;
        // Look up before inserting so a zero target cannot count an empty path.
        int count = frequencies.getOrDefault(runningSum - target, 0);
        frequencies.merge(runningSum, 1, Integer::sum);
        count += dfs(node.left, frequencies, runningSum, target);
        count += dfs(node.right, frequencies, runningSum, target);

        // Undo only this visit. A sibling cannot use a prefix from this branch.
        // Removing the last copy keeps the map bounded by the tree height.
        int frequency = frequencies.get(runningSum);
        if (frequency == 1) {
            frequencies.remove(runningSum);
        } else {
            frequencies.put(runningSum, frequency - 1);
        }
        return count;
    }

    public static void main(String[] args) {
        check(tree(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8, 3);
        check(tree(0, 0, 0), 0, 5);
        check(tree(), 0, 0);
        check(tree(1000000000, 1000000000, null, 1000000000, null, 1000000000, null, 294967296), 0, 0);
        check(tree(10, 5, 3), -2, 0);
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

    private static void check(TreeNode root, int target, int expected) {
        var actual = pathSum(root, target);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
