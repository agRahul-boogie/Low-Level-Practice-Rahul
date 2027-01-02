package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Search in Rotated Sorted Array II
 *
 * Return whether target occurs in nums. The original array was sorted in nondecreasing
 * order and then rotated by moving a prefix to the end.
 *
 * <p>Values may repeat on both sides of the rotation point. A rotation of zero positions
 * is legal. Return false for an empty array.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [2, 5, 6, 0, 0, 1, 2]
 * target = 0
 * Return  true
 * </pre>
 * The two zeros are at indices 3 and 4. Either occurrence is enough to return true.
 * Searching for 3 instead fails.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [2, 5, 6, 0, 0, 1, 2]
 * target = 3
 * Return  false
 * </pre>
 */
public class SearchRotatedSortedArrayII {
    public static boolean search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;

        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(nums[mid] == target) {
                return true;
            }
            if(low<=high && nums[mid] == nums[low] && nums[mid]== nums[high])
            {
                low++;
                high--;
                continue;
            }
//            if(low> high) return false;
            if(nums[low] <= nums[mid]) {
                if(nums[low] <= target && target < nums[mid]) {
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            else {
                if(nums[mid] < target && target <= nums[high]) {
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }

            }
        }
        return false;
    }

    public static void main(String[] args) {
        check(new int[]{2, 5, 6, 0, 0, 1, 2}, 0, true);
        check(new int[]{2, 5, 6, 0, 0, 1, 2}, 3, false);
        check(new int[]{1, 0, 1, 1, 1}, 0, true);
        check(new int[]{}, 1, false);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, boolean expected) {
        var actual = search(nums, target);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
