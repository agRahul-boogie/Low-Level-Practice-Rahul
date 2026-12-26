package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * <b>Next Permutation</b>
 * <p>Imagine listing every distinct arrangement of the input values in dictionary order. Replace
 * nums with the arrangement immediately after its current one. If the input is last, wrap around
 * to the first arrangement. The method returns void and the caller inspects the same array.
 *
 * <p>Compare two arrays from left to right. At the first position where they differ, the array
 * with the larger integer comes later. Each integer is a single item, even if it has several
 * digits.
 * <pre>
 * All arrangements of [1, 2, 3] in order
 * [1, 2, 3] → [1, 3, 2] → [2, 1, 3] → [2, 3, 1] → [3, 1, 2] → [3, 2, 1]
 *
 * Input     [1, 3, 2]
 * After     [2, 1, 3]
 * </pre>
 * <p>[2, 3, 1] is greater too, but choosing it would skip [2, 1, 3]. For [3, 2, 1], wrap around
 * to [1, 2, 3].
 *
 * <p>Keep duplicate values. For [1, 5, 1], the next distinct arrangement is [5, 1, 1]. An array
 * of equal values stays unchanged. Aim for O(n) time and O(1) extra space.
 */
public class NextPermutation {
    public static void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;
        for(int i = n-2; i>=0; i--) {
            if(nums[i] < nums[i+1]) {
                ind = i;
                break;
            }
        }
        if(ind ==-1) {
            reverse(nums, 0, n-1);
            return;
        }

        for(int i = n-1; i>=0; i--) {
            if(nums[ind] < nums[i]) {
                swap(nums, ind, i);
                break;
            }
        }
        reverse(nums, ind+1, n-1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while(start<end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int first = nums[j];
        nums[j] = nums[i];
        nums[i] = first ;
    }

    public static void main(String[] args) {
        check(new int[]{1, 3, 2}, new int[]{2, 1, 3});
        check(new int[]{3, 2, 1}, new int[]{1, 2, 3});
        check(new int[]{1, 1, 5}, new int[]{1, 5, 1});
        check(new int[]{7}, new int[]{7});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int[] expected) {
        nextPermutation(nums);
        int[] actual = nums;
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
