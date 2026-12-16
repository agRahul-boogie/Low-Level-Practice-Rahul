package org.learn.dsa.dp;

/**
 * Return the length of the longest strictly increasing subsequence.
 * A subsequence may skip elements but preserves their order.
 * Assume 0 <= nums.length <= 2,500.
 *
 * Example: [10,9,2,5,3,7,101,18] returns 4. One answer is [2,3,7,18].
 */
public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {
        throw new UnsupportedOperationException("Implement lengthOfLIS");
    }

    public static void main(String[] args) {
        check(new int[]{10,9,2,5,3,7,101,18}, 4);
        check(new int[]{0,1,0,3,2,3}, 4);
        check(new int[]{7,7,7}, 1);
        check(new int[]{5,4,3,2,1}, 1);
        check(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, 3);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        int actual = lengthOfLIS(nums);
        if (actual != expected) {
            String input = java.util.Arrays.toString(nums);
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
