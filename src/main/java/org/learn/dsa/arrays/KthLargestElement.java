package org.learn.dsa.arrays;

import java.util.PriorityQueue;

/**
 * Imagine placing every value in nums in descending order and numbering the positions
 * from 1. Return the value at position k.
 *
 * <p>Repeated values get separate positions. The largest value has rank 1 and the
 * smallest has rank nums.length. The original index is irrelevant.
 *
 * <p>The input may be unsorted and contain negative numbers. Assume 1 ≤ k ≤ nums.length.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [3, 2, 1, 5, 6, 4], k = 2  →  5
 * </pre>
 * In descending order the first two values are 6 and 5. Return the value at rank k,
 * counting from 1.
 *
 * <p><b>Another case</b>
 * <pre>
 * [5, 5, 4], k = 2  →  5
 * </pre>
 * Both copies of 5 occupy a rank. With k = 3 the answer is 4.
 */
public class KthLargestElement {
    public static int findKthLargest1(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for(int num: nums) {
            queue.add(num);
            if(queue.size()> k) {
                queue.poll();
            }
        }
        return queue.peek();
    }

    public static int findKthLargest(int[] nums, int k) {
        int[] arr = nums.clone();
        return findKthLargest(arr, nums.length-k, 0, nums.length-1 );

    }
    public static int findKthLargest(int[] nums, int target, int low, int high) {
        int i = partition(nums, low, high);
        if(i == target) return nums[target];
        else if(i < target) return findKthLargest(nums, target, i+1, high);
        else return findKthLargest(nums, target, low, i-1);
    }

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
        check(new int[]{3,2,1,5,6,4}, 2, 5);
        check(new int[]{3,2,3,1,2,4,5,5,6}, 4, 4);
        check(new int[]{5,5,4}, 2, 5);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2, Integer.MIN_VALUE);
        check(new int[]{-2}, 1, -2);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int expected) {
        if (findKthLargest(nums, k) != expected) throw new AssertionError("Expected " + expected);
    }
}
