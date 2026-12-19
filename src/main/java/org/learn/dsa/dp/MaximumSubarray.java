package org.learn.dsa.dp;

/**
 * Return the largest sum of a non-empty contiguous subarray. Assume 1 ≤ nums.length ≤
 * 100,000 and -10,000 ≤ nums[i] ≤ 10,000.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [-2, 1, -3, 4, -1, 2, 1, -5, 4]  →  6
 * </pre>
 * The segment [4, -1, 2, 1] has sum 6. Keeping the negative entry lets the segment include
 * the positive values on both sides.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [-8, -3, -5]  →  -3
 * </pre>
 * The best choice is the single entry -3. Returning zero would require an empty segment.
 */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        throw new UnsupportedOperationException("Implement maxSubArray");
    }

    public static void main(String[] args) {
        check(new int[]{-2,1,-3,4,-1,2,1,-5,4}, 6);
        check(new int[]{-8,-3,-6}, -3);
        check(new int[]{5,4,-1,7,8}, 23);
        check(new int[]{0}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        int actual = maxSubArray(nums);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{nums});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
