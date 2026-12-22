package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Product of Array Except Self
 *
 * For every index i return the product of every array entry except the one at i. Place the
 * results in the same order as the input.
 *
 * <p>Use no division. The array contains at least two integers and may include zeros. All
 * prefix, suffix and requested products fit in an int. Aim for linear time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [1, 2, 3, 4]
 * Return  [24, 12, 8, 6]
 * </pre>
 * At index 1, leave out 2 and multiply 1 × 3 × 4 to get 12. With a single zero, only the
 * position of that zero can have a nonzero product.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [-2, 0, 3]
 * Return  [0, -6, 0]
 * </pre>
 */
public class ProductExceptSelf {
    public static int[] productExceptSelf(int[] nums) {

        int ans[] = new int[nums.length];
        ans[nums.length-1] = nums[nums.length-1];
        for(int i=nums.length-2; i>=0; i--) {
            ans[i] = nums[i]*ans[i+1];
        }
        int p = 1;
        for(int i=0; i<nums.length-1; i++) {
            ans[i] = ans[i+1]*p;
            p = p*nums[i];
        }
        ans[nums.length-1] = p;
        return ans;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4}, new int[]{24, 12, 8, 6});
        check(new int[]{-2, 0, 3}, new int[]{0, -6, 0});
        check(new int[]{0, 0}, new int[]{0, 0});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int[] expected) {
        var actual = productExceptSelf(nums);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
