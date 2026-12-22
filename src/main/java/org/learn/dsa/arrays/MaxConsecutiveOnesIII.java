package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Max Consecutive Ones III
 *
 * Given a binary array, choose up to k zeros to flip to ones. Return the longest stretch
 * of consecutive ones obtainable.
 *
 * <p>Every chosen position costs one flip. You cannot delete entries or move them. k can
 * be zero. Return 0 for an empty array.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]
 * k = 2
 * Return  6
 * </pre>
 * Flip the zeros at indices 5 and 10. The suffix from index 5 through 10 becomes six ones.
 * Other zeros may remain unchanged.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [0, 0, 0]
 * k = 0
 * Return  0
 * </pre>
 */
public class MaxConsecutiveOnesIII {
    public static int longestOnes(int[] nums, int k) {
        int left = 0;
        int maxLength = 0;
        int zeroCount = 0;
        for(int right = 0; right< nums.length; right++){
            if(nums[right]==0){
                zeroCount++;
            }
            while(zeroCount>k) {
                if(nums[left]==0){
                    zeroCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        check(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2, 6);
        check(new int[]{0, 0, 0}, 0, 0);
        check(new int[]{1, 0, 1}, 1, 3);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int expected) {
        var actual = longestOnes(nums, k);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
