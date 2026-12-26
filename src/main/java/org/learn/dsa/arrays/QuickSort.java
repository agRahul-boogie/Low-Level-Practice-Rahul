package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Implement Quicksort so that the caller's array nums contains the same integers in
 * ascending order after the method returns.
 *
 * <p>Sort in place. Preserve every occurrence of repeated values. The method returns
 * void, so the caller checks the original array. Do not use a library sort or an extra
 * array in your solution.
 *
 * <p>Negative numbers, equal values and already sorted arrays are valid. An empty array
 * is already sorted.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [4, 1, 4, -2, 3]  →  [-2, 1, 3, 4, 4]
 * </pre>
 * The caller should see the sorted values in the original array, with both copies of 4
 * preserved.
 *
 * <p><b>Another case</b>
 * <pre>
 * [7, 7, 7]  →  [7, 7, 7]
 * </pre>
 * Equal values already satisfy the ordering rule. Empty and single-element arrays must
 * also remain unchanged.
 */
public class QuickSort {
    public static void quickSort(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
    }

    // Sort the inclusive range low through high.
    private static void quickSort(int[] nums, int low, int high) {
        if (low >= high) return;
        int i = partition(nums, low, high);
        quickSort(nums, low, i - 1);
        quickSort(nums, i + 1, high);


    }

    // Use nums[high] as pivot. Return its final index after partitioning.
    private static int partition(int[] nums, int low, int high) {
        int i=low;
        int j = high-1;
        while(i<=j) {
            if(nums[i] > nums[high]) {
                swap(nums, i, j);
                j--;
            }
            else i++;
        }
        swap(nums, i, high);
        return i;
    }

    

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        check();
        check(7);
        check(2, 1);
        check(4, 1, 4, -2, 3);
        check(3, 2, 1, 5, 6, 4);
        check(1, 2, 3, 4);
        check(4, 3, 2, 1);
        check(5, 5, 5, 5);
        check(Integer.MAX_VALUE, 0, Integer.MIN_VALUE);
        System.out.println("All checks passed.");
    }

    private static void check(int... nums) {
        int[] expected = nums.clone();
        Arrays.sort(expected);
        quickSort(nums);
        if (!Arrays.equals(nums, expected)) {
            throw new AssertionError("Expected " + Arrays.toString(expected)
                    + " but got " + Arrays.toString(nums));
        }
    }
}
