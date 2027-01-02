package org.learn.dsa.arrays;

/**
 * Find target in nums and return its zero-based index in the array as given. Return -1
 * when the target is absent.
 *
 * <p>The original array contained distinct integers in increasing order. A rotation cuts
 * it into two pieces and puts the second piece before the first, preserving the order
 * within each piece. For example, [1, 2, 3, 4] can become [3, 4, 1, 2].
 *
 * <p>The array may also be unrotated or empty. Aim for O(log n) time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [4, 5, 6, 7, 0, 1, 2], target = 0  →  4
 * </pre>
 * The original sorted order wrapped around after 7. Use the zero-based position in the
 * supplied array.
 *
 * <p><b>Another case</b>
 * <pre>
 * [2, 5, 8], target = 4  →  -1
 * </pre>
 * An unrotated array is valid too. No position contains 4.
 */
public class SearchRotatedSortedArray {
    public static int search(int[] nums, int target) {

        int low = 0;
        int high = nums.length-1;

        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(nums[mid] == target) {
                return mid;
            }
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
        return -1;
    }

    public static void main(String[] args) {
        check(new int[]{4, 5, 6, 7, 0, 1, 2}, 0, 4);
        check(new int[]{4, 5, 6, 7, 0, 1, 2}, 6, 2);
        check(new int[]{4, 5, 6, 7, 0, 1, 2}, 3, -1);
        check(new int[]{1, 3, 5, 7}, 7, 3);
        check(new int[]{3, 1}, 1, 1);
        check(new int[]{9}, 9, 0);
        check(new int[]{9}, 8, -1);
        check(new int[]{}, 9, -1);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int expected) {
        int actual = search(nums, target);
        if (actual != expected) {
            throw new AssertionError("Target " + target + " in " + java.util.Arrays.toString(nums)
                    + " expected index " + expected + " but got " + actual);
        }
    }
}
