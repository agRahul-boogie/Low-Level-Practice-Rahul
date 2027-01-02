package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Capacity to Ship Packages Within D Days
 *
 * A ship makes one trip per day. Packages must leave in the exact order given by weights.
 * Return the smallest integer capacity that allows all deliveries within the given number of days.
 *
 * <p>Each package is indivisible. Each trip takes a consecutive batch of the remaining
 * packages with total weight at most the fixed capacity. Weights and days are positive,
 * the list is nonempty and the total fits in an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * weights = [3, 2, 2, 4, 1, 4]
 * days = 3
 * Return  6
 * </pre>
 * Capacity 6 allows batches [3,2], [2,4], [1,4]. Capacity 5 forces at least four trips
 * because the second 2 cannot share a trip with the following 4.
 *
 * <p><b>Another case</b>
 * <pre>
 * weights = [1, 2, 3]
 * days = 1
 * Return  6
 * </pre>
 */
public class ShipPackagesWithinDays {
    public static int shipWithinDays(int[] weights, int days) {
        int low = 1;
        int high =0;
        for(int weight: weights) {
            low = Math.max(low, weight);
            high = high + weight;
        }
        int ans = high;
        while(low<=high) {
            int mid = high - (high-low)/2;
            if(isPossible(weights, mid, days)) {
                ans = mid;
                high = mid-1;
            }
            else {
                low = mid+1;
            }

        }
        return ans;
    }

    private static boolean isPossible(int[] weights, int itemPerDay, int days) {
        int itemRunningFrequency = itemPerDay;
        for(int weight: weights) {
            if(itemRunningFrequency < weight) {
                itemRunningFrequency = itemPerDay;
                days--;
            }
            itemRunningFrequency = itemRunningFrequency - weight;
            if(days<=0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check(new int[]{3, 2, 2, 4, 1, 4}, 3, 6);
        check(new int[]{1, 2, 3}, 1, 6);
        check(new int[]{8, 1}, 4, 8);
        System.out.println("All checks passed.");
    }

    private static void check(int[] weights, int days, int expected) {
        var actual = shipWithinDays(weights, days);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
