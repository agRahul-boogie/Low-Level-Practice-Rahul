package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * temperatures[i] is the reading on day i. Return an array of the same length giving the
 * wait in days until the next warmer reading for each day.
 *
 * <p>For each day i, find the first later day j with a strictly higher temperature. The
 * result at i is j - i. Equal readings do not qualify and you cannot wrap around to the
 * start.
 *
 * <p>Use 0 wherever there is no warmer day ahead. Empty input produces an empty array.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [73, 74, 75, 71, 69, 72, 76, 73]  →  [1, 1, 4, 2, 1, 1, 0, 0]
 * </pre>
 * The day at 75 waits four days for 76. The cooler days in between still count toward
 * the wait.
 *
 * <p><b>Another case</b>
 * <pre>
 * [70, 70, 71]  →  [2, 1, 0]
 * </pre>
 * An equal temperature does not end the wait. The last day always has a wait of zero.
 */
public class DailyTemperatures {
    class Node {
        int element;
        int index;
        public Node(int element, int index) {
            this.element = element;
            this.index = index;
        }
    }

    public static int[] dailyTemperatures(int[] temperatures) {
        // TODO: Write your solution here.


        int[] ans = new int[temperatures.length];
        if(temperatures.length ==0 || temperatures.length ==1) {
            return ans;
        }
        int n = temperatures.length;
        for(int left = n-2; left >=0; left--) {
            int right = left+1;
            while(right<n && temperatures[right] <= temperatures[left]) {
                if(ans[right] == 0) {
                    right = n;
                    break;
                }
                right = ans[right] + right;
            }
            if(right<n) {
                ans[left] = right-left;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[]{73, 74, 75, 71, 69, 72, 76, 73}, new int[]{1, 1, 4, 2, 1, 1, 0, 0});
        check(new int[]{30, 40, 50, 60}, new int[]{1, 1, 1, 0});
        check(new int[]{60, 50, 40, 30}, new int[]{0, 0, 0, 0});
        check(new int[]{70, 70, 71}, new int[]{2, 1, 0});
        check(new int[]{75, 75}, new int[]{0, 0});
        check(new int[]{42}, new int[]{0});
        check(new int[]{}, new int[]{});
        System.out.println("All checks passed.");
    }

    private static void check(int[] temperatures, int[] expected) {
        int[] actual = dailyTemperatures(temperatures);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError("Input " + Arrays.toString(temperatures) + " expected "
                    + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
        }
    }
}
