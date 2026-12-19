package org.learn.dsa.dp;

/**
 * Return the length of the longest strictly increasing subsequence. A subsequence may skip
 * elements but preserves their order. Assume 0 ≤ nums.length ≤ 2,500.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [10, 9, 2, 5, 3, 7, 101, 18]  →  4
 * </pre>
 * Both [2, 3, 7, 18] and [2, 5, 7, 101] qualify. Return their length. The chosen indices
 * must increase.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [4, 4, 4]  →  1
 * </pre>
 * Equal values cannot extend a strictly increasing sequence. An empty array returns 0.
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
