package org.learn.dsa.heaps;

import java.util.*;

/**
 * Top K Frequent Elements
 *
 * Return the k distinct integer values that occur most often in nums. Return the values in
 * any order.
 *
 * <p>Rank by frequency. Each result appears once. k is positive and at most the number of
 * distinct values. There is no tie across the selection boundary.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [1, 1, 1, 2, 2, 3]
 * k = 2
 * Return  [1, 2]
 * </pre>
 * The value 1 occurs three times, 2 twice and 3 once. Select 1 and 2 even though 3 is
 * numerically largest.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [-1, -1, 0]
 * k = 1
 * Return  [-1]
 * </pre>
 */
public class TopKFrequentElements {
    public static int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            minHeap.add(entry);
            if(minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] ans = new int[k];
        for(int i=k-1; i>=0; i--) {
            ans[i] = minHeap.poll().getKey();
        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[]{1, 1, 1, 2, 2, 3}, 2, new int[]{1, 2});
        check(new int[]{-1, -1, 0}, 1, new int[]{-1});
        check(new int[]{4, 5}, 2, new int[]{4, 5});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int k, int[] expected) {
        var actual = topKFrequent(nums, k);
        Arrays.sort(actual);
        Arrays.sort(expected);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
