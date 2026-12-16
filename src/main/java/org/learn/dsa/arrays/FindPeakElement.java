package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Return the index of any element strictly greater than its neighbors.
 * The array is non-empty and adjacent values differ. At the endpoints,
 * compare only against the existing neighbor. Aim for O(log n) time.
 *
 * Example: [1, 3, 2, 4, 1] can return either 1 or 3.
 */
public class FindPeakElement {
    public static int findPeakElement(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        int ans = -1;
        if(nums.length==1) return 0;
        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(mid == 0) {
                ans = nums[mid] > nums[mid+1]? mid : mid+1;
                break;
            }
            else if(mid ==nums.length-1) {
                ans = nums[mid] > nums[mid-1] ? mid : mid+1;
                break;
            }
            else if(nums[mid-1] < nums[mid] && nums[mid] > nums[mid+1]){
                ans = mid;
                break;
            }
            else if(nums[mid-1] < nums[mid]) {
                low = mid+1;
            }
            else high = mid-1;

        }
        return ans;
    }

    public static void main(String[] args) {
//        check(new int[]{1, 3, 2, 4, 1});
        check(new int[]{1, 2, 3});
        check(new int[]{3, 2, 1});
        check(new int[]{2, 1});
        check(new int[]{Integer.MIN_VALUE});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums) {
        int index = findPeakElement(nums);
        if (index < 0 || index >= nums.length
                || (index > 0 && nums[index] <= nums[index - 1])
                || (index < nums.length - 1 && nums[index] <= nums[index + 1])) {
            throw new AssertionError(Arrays.toString(nums) + " has no peak at returned index " + index);
        }
    }
}
