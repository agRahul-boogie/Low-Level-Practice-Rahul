package org.learn.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/**
 * 3Sum
 *
 * Return every distinct triple of values from nums whose sum is zero. Choose three
 * different indices for each triple. Return an empty list if no triple works.
 *
 * <p>The array may contain duplicates. Two triples with the same values in different
 * orders count once. A value can appear twice in a triple only if two copies exist. Any
 * order is accepted. Up to 3,000 entries with absolute value at most 100,000.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [-1, 0, 1, 2, -1, -4]
 * Return  [[-1, -1, 2], [-1, 0, 1]]
 * </pre>
 * The two copies of -1 allow [-1,-1,2]. Either copy can also be used with 0 and 1, but
 * that gives just one more distinct triple.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [0, 0, 0, 0]
 * Return  [[0, 0, 0]]
 * </pre>
 */
public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> ans = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            int j = i+1;
            int k = nums.length-1;
            while(j<k) {
                int sum = nums[i] + nums[j] + nums[k];
                if(sum ==0) {
                    ans.add(List.of(nums[i],nums[j], nums[k]));
                    j++;
                    k--;
                }
                else if(sum<0) {
                    j++;
                }
                else k--;
            }
        }
        return new ArrayList<>(ans);
    }

    public static void main(String[] args) {
        check(new int[]{-1, 0, 1, 2, -1, -4}, List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
        check(new int[]{0, 0, 0, 0}, List.of(List.of(0, 0, 0)));
        check(new int[]{1, 2, -2}, List.of());
        check(new int[]{}, List.of());
        System.out.println("All checks passed.");
    }

    private static Set<List<Integer>> normalized(List<List<Integer>> rows) {
        var result = new HashSet<List<Integer>>();
        for (var row : rows) {
            var copy = new ArrayList<>(row);
            Collections.sort(copy);
            result.add(copy);
        }
        return result;
    }

    private static void check(int[] nums, List<List<Integer>> expected) {
        var actual = threeSum(nums);
        if (!(actual.size() == expected.size() && normalized(actual).equals(normalized(expected)))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
