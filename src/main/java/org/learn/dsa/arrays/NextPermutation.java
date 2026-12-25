package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Next Permutation
 *
 * Rearrange nums in place into the next distinct ordering in lexicographic order. This is
 * the order obtained by comparing values at the first position where two arrays differ.
 *
 * <p>Use each entry exactly once. If the current ordering is the largest, wrap around to
 * the smallest. Use constant extra space. The checks show the array after the call.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [1, 3, 2]
 * After the call  [2, 1, 3]
 * </pre>
 * The permutations begin [1,2,3], [1,3,2], [2,1,3]. The next arrangement after the second
 * is therefore the third.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [3, 2, 1]
 * After the call  [1, 2, 3]
 * </pre>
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
