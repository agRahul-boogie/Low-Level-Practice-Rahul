package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum
 *
 * Find two different positions in nums whose values add up to target. Return their zero-
 * based indices in either order. Exactly one pair exists.
 *
 * <p>Values can repeat and can be negative. A single entry cannot supply both numbers.
 * Sums fit in an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [2, 7, 11, 15]
 * target = 9
 * Return  [0, 1]
 * </pre>
 * At positions 0 and 1 the values 2 and 7 add to 9. The answer contains positions, so
 * returning the values themselves would be incorrect.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [3, 3]
 * target = 6
 * Return  [0, 1]
 * </pre>
 */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> maps = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            int item = target - nums[i];
            if(maps.containsKey(item)) {
                return new int[]{i, maps.get(item)};
            }
            maps.put(nums[i], i);
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 11, 15}, 9, new int[]{0, 1});
        check(new int[]{3, 3}, 6, new int[]{0, 1});
        check(new int[]{-5, 2, 4}, -1, new int[]{0, 2});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int[] expected) {
        int[] original = nums.clone();
        var actual = twoSum(nums, target);
        if (!(actual != null && actual.length == 2 && actual[0] != actual[1]
                && original[actual[0]] + original[actual[1]] == target)) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
