package org.learn.dsa.trees;

import com.sun.source.tree.Tree;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * <b>Construct a Binary Tree from Preorder and Inorder</b>
 * <p>You receive two recordings of visits to the same binary tree. Recreate its nodes and left
 * and right links. Return the root. The values are unique and the recordings are consistent. The
 * tree can have any shape.
 *
 * <p>Preorder visits the root, then the entire left subtree, then the entire right subtree.
 * Inorder visits the entire left subtree, then the root, then the entire right subtree. Apply the
 * same rule inside each subtree.
 * <pre>
 * preorder = [3, 9, 20, 15, 7]
 * inorder  = [9, 3, 15, 20, 7]
 *
 * Expected tree          3
 *                       / \
 *                      9   20
 *                         /  \
 *                        15   7
 * </pre>
 * <p>Check the subtree at 20. Preorder records 20, 15, 7 because the parent comes first. Inorder
 * records 15, 20, 7 because the parent comes between its children.
 *
 * <p>The tests display the result level by level as [3, 9, 20, null, null, 15, 7]. Both nulls
 * belong to 9. Two empty arrays give a null root. Aim for O(n) time and O(n) extra space.
 */
public class BuildTreeFromTraversals {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<inorder.length;i++) {
            map.put(inorder[i],i);
        }
        return buildTree(preorder, 0, preorder.length-1, inorder, 0, inorder.length-1, map);

    }

    public static TreeNode buildTree(int[] preorder,int preI, int preE, int[] inorder, int inI, int inE, Map<Integer, Integer> inMap) {
        if(preI > preE) {
            return null;
        }
        int curr = preorder[preI];
        int inorderIndex = inMap.get(curr);
        int elementInBetween = inorderIndex - inI;
        TreeNode root = new TreeNode(preorder[preI]);

        root.left = buildTree(preorder, preI+1, preI+elementInBetween, inorder, inI, inI + elementInBetween, inMap);
        root.right = buildTree(preorder, preI+elementInBetween+1, preE, inorder, inI + elementInBetween+1, inE , inMap);
        return root;

    }


    public static void main(String[] args) {
        check(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7}, tree(3, 9, 20, null, null, 15, 7));
        check(new int[]{}, new int[]{}, tree());
        check(new int[]{1, 2}, new int[]{2, 1}, tree(1, 2));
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

    private static void check(int[] preorder, int[] inorder, TreeNode expected) {
        var actual = buildTree(preorder, inorder);
        if (!(same(actual, expected))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
