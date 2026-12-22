package org.learn.dsa.arrays;

import java.util.*;

/**
 * Longest Consecutive Sequence
 *
 * Find the length of the longest run of consecutive integer values present anywhere in
 * nums. Return 0 for an empty input.
 *
 * <p>Input order is irrelevant. Duplicate copies do not extend a run. Values range from -1
 * billion to 1 billion. Aim for linear expected time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [100, 4, 200, 1, 3, 2]
 * Return  4
 * </pre>
 * The values 1, 2, 3 and 4 form a run even though they arrive out of order. Neither 100
 * nor 200 can extend it.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [-1, 0, 0, 1]
 * Return  3
 * </pre>
 */
public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        if(nums.length ==0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int n: nums) set.add(n);
        int max = 1;
        for(int i: set) {
            if(!set.contains(i-1)) {
                int num = 1;
                while(set.contains(i+num)) {
                    num++;
                }
                max = Math.max(max, num);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        check(new int[]{100, 4, 200, 1, 3, 2}, 4);
        check(new int[]{-1, 0, 0, 1}, 3);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        var actual = longestConsecutive(nums);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
