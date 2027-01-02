package org.learn.dsa.greedy;

import java.util.Arrays;
import java.util.Objects;

/**
 * <b>Gas Station</b>
 * <p>A car starts with an empty tank at a station of your choice. Drive clockwise for exactly one
 * lap. At station i, collect gas[i] units first, then spend cost[i] units to reach the next
 * station. After the last station, the next stop is station 0.
 *
 * <p>Fuel carries over between stops. The tank has no upper limit, but it can never drop below
 * zero. Arriving with exactly zero is allowed. Return the zero-based starting index, or -1 if
 * every start fails. A valid start is unique when one exists.
 * <pre>
 * gas  = [1, 2, 3, 4, 5]
 * cost = [3, 4, 5, 1, 2]
 *
 * Start at 3     Arrive with    Collect    Spend    Arrive at next with
 * 3                   0            4         1              3
 * 4                   3            5         2              6
 * 0                   6            1         3              4
 * 1                   4            2         4              2
 * 2                   2            3         5              0
 * Return 3
 * </pre>
 * <p>You reach station 3 again after five trips. Starting at station 0 would fail immediately
 * because 1 unit cannot pay for a trip costing 3.
 *
 * <p>For gas = [2, 3, 4] and cost = [3, 4, 3], return -1. The whole lap costs 10 units and all
 * stations together supply only 9.
 *
 * <p>The arrays are nonempty, equally long and contain nonnegative integers. Aim for O(n) time
 * and O(1) extra space.
 */
public class GasStation {
    /**
     * Rahul's solution — simulate the circular route and skip failed candidates.
     * Each failed attempt advances start by exactly the number of stations tested.
     * Even with wraparound, we visit at most 2n - 1 stations. O(n) time, O(1) space.
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0;
        while (start < gas.length) {
            int i = 0;
            long currentBalance = 0;
            while (i < gas.length) {
                int index = (int) (((long) i + start) % gas.length);
                currentBalance += gas[index] - cost[index];
                if (currentBalance < 0) {
                    // We reached each intermediate station with nonnegative fuel.
                    // Starting there empty cannot get us past the same failure.
                    if (i >= gas.length - start) return -1; // Already wrapped around.
                    start += i + 1;
                    break;
                }
                i++;
            }
            if (i == gas.length) return start;
        }
        return -1;
    }

    /**
     * ChatGPT's solution — one forward pass. O(n) time, O(1) space.
     * totalBalance tracks the cumulative net fuel from station 0.
     * currentBalance tracks only the fuel gained since the latest candidate start.
     */
    public static int canCompleteCircuitSinglePass(int[] gas, int[] cost) {
        int start = 0;
        long currentBalance = 0;
        long totalBalance = 0;

        for (int i = 0; i < gas.length; i++) {
            long net = (long) gas[i] - cost[i];
            totalBalance += net;
            currentBalance += net;

            // A negative balance means the cumulative total just reached a new low.
            // Skip this failed segment and try the station immediately after it.
            if (currentBalance < 0) {
                start = i + 1;
                currentBalance = 0;
            }
        }

        // Why no second lap? Let M be the lowest cumulative total, including the initial 0.
        // Starting just after M keeps the tank nonnegative up to the end of the array.
        // We reach station 0 with totalBalance - M. Every prefix adds at least M,
        // so the tank stays at or above totalBalance throughout the remaining trip.
        // Example net gains [3, -5, 2, -6, 4, 3] give M = -6 and totalBalance = 1.
        // Start at index 4, reach station 0 with 7 and cover even the worst deficit of 6.
        return totalBalance >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}, 3);
        check(new int[]{2, 3, 4}, new int[]{3, 4, 3}, -1);
        check(new int[]{5}, new int[]{5}, 0);
        check(new int[]{3, 0, 2, 0, 4, 3}, new int[]{0, 5, 0, 6, 0, 0}, 4);
        check(new int[]{Integer.MAX_VALUE, 1, 0}, new int[]{0, 0, Integer.MAX_VALUE}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] gas, int[] cost, int expected) {
        verify("Circular", canCompleteCircuit(gas, cost), expected);
        verify("Single pass", canCompleteCircuitSinglePass(gas, cost), expected);
    }

    private static void verify(String method, int actual, int expected) {
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError(method + " expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
