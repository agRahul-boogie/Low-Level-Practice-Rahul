package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * <b>Maximum Subarray</b>
 * <p>Imagine each entry is one day's profit or loss. Choose one uninterrupted period of at least
 * one day and return its largest possible total. You choose both endpoints and must include every
 * entry between them.
 *
 * <p>A single day or the entire array can be optimal. Preserve the original array.
 * <pre>
 * Index      0   1   2   3   4   5   6   7   8
 * nums      -2   1  -3   4  -1   2   1  -5   4
 * Chosen                 4  -1   2   1
 * Return     6
 * </pre>
 * <p>Indices 3 through 6 give 4 - 1 + 2 + 1 = 6. Choosing just 4, 2 and 1 would give 7 but would
 * skip the loss between them. Extending through the last two days lowers the total to 5.
 *
 * <p>For [-8, -3, -5], return -3. Choosing zero days is forbidden. For [5, 4, -1, 7, 8], the
 * entire array gives 23.
 *
 * <p>There are 1 to 100,000 entries between -10,000 and 10,000. Aim for O(n) time and O(1) extra
 * space.
 */
public class MaximumSubarray {


    public static int maxSubArrayTabulation(int[] nums) {
        int [] dp = new int[nums.length + 1];
        Arrays.fill(dp, -1);
        dp[0] = nums[0];
        int[] max = new int[1];
        max[0] = nums[0];

        for(int index = 1; index < nums.length; index++) {
            int ans;
            if (nums[index] < 0) {
                ans = Math.max(nums[index], nums[index] + dp[index - 1]);
            } else {
                ans = nums[index] + (Math.max(dp[index - 1], 0));
            }
            dp[index] = ans;
            max[0] = Math.max(ans, max[0]);
        }

        return max[0];
    }

    // Kadane's algorithm uses O(n) time and O(1) extra space.
    public static int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int sum =0;
        for(int i=0; i<nums.length; i++) {
            sum = sum + nums[i];
            // Record the sum before dropping a negative prefix so all-negative inputs work.
            max = Math.max(sum, max);
            if(sum<0) sum =0;

        }
        return max;
    }


    public static int maxSubArray1(int[] nums) {
        int [] dp = new int[nums.length + 1];
        Arrays.fill(dp, -1);
        int[] max = new int[1];
        max[0] = Integer.MIN_VALUE;
         maxSubArray(nums, 0, dp, max);
         return max[0];
    }


    public static int maxSubArray(int[] nums, int index, int[]dp, int[] max) {
        int ans;
        if(index == nums.length-1) {
            ans = nums[index];
        }
        else if(dp[index] != -1) {
            ans = dp[index];
        }
        else {

            if(nums[index] <0) {
                ans = Math.max(nums[index],nums[index]+ maxSubArray(nums, index+1, dp, max));
            }
            else {
                ans = nums[index]+ (Math.max(maxSubArray(nums, index + 1, dp, max), 0));
            }


        }
        max[0] = Math.max(ans, max[0]);
        return dp[index] = ans;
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
            String input = Arrays.toString(nums);
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
