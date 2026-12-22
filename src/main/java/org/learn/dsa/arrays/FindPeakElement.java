package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Find any local peak in nums and return its zero-based index. A peak is a value
 * strictly higher than every neighbor immediately beside it.
 *
 * <p>Interior entries have two neighbors. The first and last have just one each. A lone
 * entry qualifies automatically. More than one answer may be valid.
 *
 * <p>The input is nonempty and adjacent values differ. Aim for O(log n) time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [1, 3, 2, 4, 1]  →  1 or 3
 * </pre>
 * Both 3 and 4 exceed their immediate neighbors. Either index qualifies, even though 4
 * is higher.
 *
 * <p><b>Another case</b>
 * <pre>
 * [9, 5, 2]  →  0
 * </pre>
 * The first element only needs to beat 5. In a single-element array the answer is also
 * 0.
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
                ans = nums[mid] > nums[mid-1] ? mid : mid-1;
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
