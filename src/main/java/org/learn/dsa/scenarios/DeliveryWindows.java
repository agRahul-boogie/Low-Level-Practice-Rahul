package org.learn.dsa.scenarios;

import java.util.Arrays;
import java.util.Objects;

/**
 * Delivery Windows
 *
 * A grocery store publishes delivery slots before opening. Each row of slots is
 * [startMinute,endMinute,remainingCapacity]. An order gives [earliestMinute,latestMinute]
 * and requires one entire slot inside that range. Customers may request the same range.
 * Process orders in arrival order, without moving a confirmed order to another slot.
 *
 * <p>Among eligible slots with positive capacity choose the earliest start, breaking ties
 * by the original zero-based slot index. A slot ending exactly at the requested latest
 * minute is eligible. Decrease capacity only for the selected slot. A rejected order must
 * leave every capacity unchanged.
 *
 * <p>Return one slot index per order, or -1 when none fits. Slots can be unsorted and
 * overlap. All times refer to one day and all ranges have positive duration. There are at
 * most 500 slots and 1,000 orders. Keep the input arrays unchanged.
 *
 * <p><b>Worked example</b>
 * <pre>
 * slots = [[60, 120, 1], [0, 60, 1]]
 * orders = [[0, 120], [0, 60], [60, 120]]
 * Return  [1, -1, 0]
 * </pre>
 * The first customer receives slot 1 because it starts earlier. The second request fits
 * only that now-full slot. The third can use slot 0, which ends exactly at 120.
 *
 * <p><b>Another case</b>
 * <pre>
 * slots = [[10, 30, 1], [10, 20, 1]]
 * orders = [[10, 30], [10, 30], [10, 30]]
 * Return  [0, 1, -1]
 * </pre>
 */
public class DeliveryWindows {
    public static int[] assignSlots(int[][] slots, int[][] orders) {
        int[] ans = new int[orders.length];
        int[] capacity = new int[slots.length];
        for (int i =0; i<slots.length; i++) {
            capacity[i] = slots[i][2];
        }
        for(int i=0; i<orders.length; i++) {
            int bestTime = -1;
            for(int j=0; j<slots.length; j++) {
                if(capacity[j]>0 && orders[i][0] <= slots[j][0] && orders[i][1] >= slots[j][1]) {
                    if(bestTime ==-1 || slots[bestTime][0] > slots[j][0]){
                        bestTime = j;
                    }
                }
            }
            ans[i] = bestTime;
            if(bestTime != -1)
                capacity[bestTime]--;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[][]{{60, 120, 1}, {0, 60, 1}}, new int[][]{{0, 120}, {0, 60}, {60, 120}}, new int[]{1, -1, 0});
        check(new int[][]{{10, 30, 1}, {10, 20, 1}}, new int[][]{{10, 30}, {10, 30}, {10, 30}}, new int[]{0, 1, -1});
        check(new int[][]{}, new int[][]{{0, 10}}, new int[]{-1});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] slots, int[][] orders, int[] expected) {
        var actual = assignSlots(slots, orders);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
