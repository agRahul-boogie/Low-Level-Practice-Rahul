package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Count the nonempty consecutive blocks of nums whose entries add up to exactly k.
 * Return the number of such blocks.
 *
 * <p>A block is identified by its start and end indices. Blocks may overlap, and two
 * blocks containing identical values count separately if their indices differ. For k =
 * 0, the empty block is still excluded.
 *
 * <p>The input can be empty and contains at most 20,000 integers between -1,000 and
 * 1,000. Both zeros and negative values are allowed.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [1, 1, 1], k = 2  →  2
 * </pre>
 * The pairs at indices 0 through 1 and 1 through 2 both count, even though they overlap.
 *
 * <p><b>Another case</b>
 * <pre>
 * [1, -1, 0], k = 0  →  3
 * </pre>
 * The qualifying ranges are [1, -1], [0] and the entire array. An empty range never
 * counts.
 */
public class SubarraySumEqualsK {
    public static int subarraySum(int[] nums, int k) {
        // TODO: Write your solution here.

        int runningSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans = 0;
        for (int num: nums) {
            runningSum +=num;
            ans += map.getOrDefault(runningSum-k , 0);
            map.put(runningSum, map.getOrDefault(runningSum,0)+1);

        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[]{1, 1, 1}, 2, 2);
        check(new int[]{1, 2, 3}, 3, 2);
        check(new int[]{1, -1, 0}, 0, 3);
        check(new int[]{0, 0, 0}, 0, 6);
        check(new int[]{-1, -1, 1}, -1, 3);
        check(new int[]{2, 4}, 1, 0);
        check(new int[]{}, 0, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int expected) {
        int actual = subarraySum(nums, k);
        if (actual != expected) {
            throw new AssertionError("Array " + Arrays.toString(nums) + ", k " + k
                    + " expected " + expected + " but got " + actual);
        }
    }
}
