package org.learn.dsa.greedy;

import java.util.Arrays;
import java.util.Objects;

/**
 * Jump Game
 *
 * Start at index 0 of a nonempty array. Return whether you can reach its final index.
 *
 * <p>At index i you may jump forward any positive number of positions up to nums[i]. Every
 * entry is nonnegative. Zero prevents you from leaving that position, but you can jump
 * over it.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [2, 3, 1, 1, 4]
 * Return  true
 * </pre>
 * Jump from 0 to 1, then use the 3 there to reach index 4. In the second case every route
 * toward index 4 stops at or before the zero.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [3, 2, 1, 0, 4]
 * Return  false
 * </pre>
 */
public class JumpGame {
    public static boolean canJump(int[] nums) {
        int farthest = 0;
        for(int i=0; i<nums.length; i++) {
            if(farthest < i) return false;
            farthest = Math.max(farthest, i+ nums[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        check(new int[]{2, 3, 1, 1, 4}, true);
        check(new int[]{3, 2, 1, 0, 4}, false);
        check(new int[]{0}, true);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, boolean expected) {
        var actual = canJump(nums);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
