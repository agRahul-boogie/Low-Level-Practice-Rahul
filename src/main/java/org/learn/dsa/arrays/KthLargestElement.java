package org.learn.dsa.arrays;

/**
 * Return the kth largest value in an unsorted array. Equal values occupy
 * separate positions in the ranking. Assume 1 <= k <= nums.length.
 * Example: [3,2,1,5,6,4] with k = 2 returns 5.
 */
public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        throw new UnsupportedOperationException("Implement findKthLargest");
    }

    public static void main(String[] args) {
        check(new int[]{3,2,1,5,6,4}, 2, 5);
        check(new int[]{3,2,3,1,2,4,5,5,6}, 4, 4);
        check(new int[]{5,5,4}, 2, 5);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2, Integer.MIN_VALUE);
        check(new int[]{-2}, 1, -2);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int expected) {
        if (findKthLargest(nums, k) != expected) throw new AssertionError("Expected " + expected);
    }
}
