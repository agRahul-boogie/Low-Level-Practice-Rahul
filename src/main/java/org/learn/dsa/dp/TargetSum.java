package org.learn.dsa.dp;

/**
 * Assign either + or - to every element. Count the assignments whose sum is target.
 * Assigning + or - to a zero counts as two distinct choices. Assume 1 ≤ nums.length ≤ 20,
 * nums[i] ≥ 0, and the array sum is at most 1,000. The target is between -1,000 and 1,000
 * inclusive.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [1, 1, 1, 1, 1], target = 3  →  5
 * </pre>
 * Exactly one entry must receive a minus sign. Each of the five positions gives a distinct
 * assignment.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [0, 1], target = 1  →  2
 * </pre>
 * Both +0 + 1 and -0 + 1 qualify. Every position receives a sign, including zeros.
 */
public class TargetSum {
    public static int findTargetSumWays(int[] nums, int target) {
        throw new UnsupportedOperationException("Implement findTargetSumWays");
    }

    public static void main(String[] args) {
        check(new int[]{1,1,1,1,1}, 3, 5);
        check(new int[]{1}, -1, 1);
        check(new int[]{1,2}, 0, 0);
        check(new int[]{0,0,1}, 1, 4);
        check(new int[]{0}, 0, 2);
        check(new int[]{2}, 3, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int expected) {
        int actual = findTargetSumWays(nums, target);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{nums, target});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
