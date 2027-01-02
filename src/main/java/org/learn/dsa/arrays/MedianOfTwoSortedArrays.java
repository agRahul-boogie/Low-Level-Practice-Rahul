package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Median Of Two Sorted Arrays
 *
 * Find the median of the values in two nondecreasing arrays taken together. Return a
 * double.
 *
 * <p>At least one array is nonempty. For an odd count take the middle value. For an even
 * count take the arithmetic mean of the two middle values. Count duplicates separately.
 * Aim for logarithmic time in the combined length.
 *
 * <p><b>Worked example</b>
 * <pre>
 * first = [1, 3]
 * second = [2, 4]
 * Return  2.5
 * </pre>
 * The combined order is [1,2,3,4]. The middle values are 2 and 3, giving 2.5. Use a
 * numeric type that can hold their sum.
 *
 * <p><b>Another case</b>
 * <pre>
 * first = []
 * second = [1, 2, 3]
 * Return  2.0
 * </pre>
 */
public class MedianOfTwoSortedArrays {
    public static double findMedianSortedArrays(int[] first, int[] second) {

        int n1 = first.length;
        int n2 = second.length;
        // Search the shorter array so n1 <= left <= n2. Every cut in first then gives a valid cut in second.
        if(n1 > n2) {
            return findMedianSortedArrays(second, first);
        }
        int n = n1 + n2;
        int low = 0;
        // A cut counts elements taken from first. Both zero and all n1 elements are valid.
        int high = n1;
        // Round up so the left side contains the median when the total is odd.
        int left = (n+1)/2;

        while(low <= high) {
            int mid1 = (low + high)/2;

            // The two cuts must put exactly left elements on the combined left side.
            int mid2 = left-mid1;

            // Use extreme values for missing neighbors so an empty side never blocks a valid cut.
            int l1 = mid1 > 0 ? first[mid1-1] : Integer.MIN_VALUE;
            int r1 = mid1< n1 ? first[mid1] : Integer.MAX_VALUE;
            int l2 = mid2 > 0 ? second[mid2-1] : Integer.MIN_VALUE;
            int r2 = mid2< n2 ? second[mid2] : Integer.MAX_VALUE;

            // Each array is sorted, so only the two cross-array comparisons remain.
            if(l1 <= r2 && l2 <= r1) {
                if(n%2==0) {
                    // Average the largest left and smallest right values. Widen before adding to avoid overflow.
                    return (double) ((long)Math.max(l1, l2) + Math.min(r1, r2)) /2.0;
                }
                else {
                    // With an odd total, the extra element on the left is the median.
                    return Math.max(l1, l2);
                }
            }
            else if(l1 > r2) {
                // The last value taken from first exceeds the next value in second. Take fewer from first.
                high = mid1-1;
            }
            else {
                // Here l2 > r1, so take more from first and fewer from second.
                low = mid1+1;
            }


        }
        return 0;
    }

    public static void main(String[] args) {
        check(new int[]{1, 3}, new int[]{2, 4}, 2.5);
        check(new int[]{}, new int[]{1, 2, 3}, 2.0);
        check(new int[]{2147483647}, new int[]{2147483647}, 2147483647.0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] first, int[] second, double expected) {
        var actual = findMedianSortedArrays(first, second);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
