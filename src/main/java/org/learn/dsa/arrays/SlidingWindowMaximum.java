package org.learn.dsa.arrays;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * A window covers k consecutive entries of nums. Start over the first k entries and
 * slide one position to the right at a time. Return the largest value seen in each
 * complete window.
 *
 * <p>Keep the results in window order. For n entries there are n - k + 1 results. A
 * value may appear in several overlapping windows. Stop when the window reaches the last
 * entry.
 *
 * <p>Values can be negative or repeated. Assume 1 ≤ k ≤ nums.length.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [1, 3, -1, -3, 5], k = 3  →  [3, 3, 5]
 * </pre>
 * The windows are [1, 3, -1], [3, -1, -3] and [-1, -3, 5]. The same 3 wins twice.
 *
 * <p><b>Another case</b>
 * <pre>
 * [-4, -2, -2], k = 3  →  [-2]
 * </pre>
 * A full-length window produces one maximum. With k = 1 every value is its own maximum.
 */
public class SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int []ans = new int[nums.length+1-k];

       /*for(int i=0; i<nums.length-k+1; i++) {
           int max=Integer.MIN_VALUE;
           for(int j=i; j<i+k; j++) {
               max = Math.max(max, nums[j]);
           }
           ans[i] = max;
       }*/
        Deque<Integer> queue = new ArrayDeque<>();
        int i=0;
        while(i<nums.length) {
            while(!queue.isEmpty() && nums[queue.getLast()] <= nums[i]) {
                queue.pollLast();
            }
            queue.offerLast(i);
            if(!queue.isEmpty() && queue.getFirst() < (i-k+1)) {
                queue.pollFirst();
            }

            if(i >= k-1) {
                ans[i-k+1] = nums[queue.getFirst()];
            }
            i++;
        }
       return ans;
    }

    public static void main(String[] args) {
        check(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3, new int[]{3, 3, 5, 5, 6, 7});
        check(new int[]{4, 3, 2, 1}, 2, new int[]{4, 3, 2});
        check(new int[]{1, 2, 3, 4}, 2, new int[]{2, 3, 4});
        check(new int[]{4, 4, 2}, 2, new int[]{4, 4});
        check(new int[]{-4, -2, -5}, 3, new int[]{-2});
        check(new int[]{2, -1, 3}, 1, new int[]{2, -1, 3});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int[] expected) {
        int[] actual = maxSlidingWindow(nums, k);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError("Input " + Arrays.toString(nums) + " with k=" + k
                    + " expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
        }
    }
}

/*
{1, 3, -1, -3, 5, 3, 6, 7}
{1, 3, 3,  3, 5, 5, 6, 7}
{1, 1, -1,-3, -3, -3,-3,-3}
{3, 3, 5, 5, 6, 7}

{4, 3, 2, 1}
{4, 4, 4, 4}
{4, 3, 2, 1}
{4,
 */
