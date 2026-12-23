package org.learn.dsa.greedy;

import java.util.Arrays;
import java.util.Objects;

/**
 * Jump Game II
 *
 * Start at index 0. Return the fewest forward jumps needed to land on the final index.
 *
 * <p>Each nonnegative entry gives the maximum distance of a jump from that index. You may
 * choose a shorter jump. Inputs are nonempty and guaranteed reachable. Count jumps,
 * excluding the starting position.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [2, 3, 1, 1, 4]
 * Return  2
 * </pre>
 * The route 0 → 1 → 4 uses two jumps. Taking the maximum first jump to index 2 would
 * require more moves.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [0]
 * Return  0
 * </pre>
 */
public class JumpGameII {
    public static int jump(int[] nums) {
        int i;
        int currentEnd = 0;
        int jumps=0;
        int farthest = 0;
        for( i=0; i<nums.length-1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if(currentEnd == i){
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        check(new int[]{2, 3, 1, 1, 4}, 2);
        check(new int[]{0}, 0);
        check(new int[]{1, 1, 1, 1}, 3);
        check(new int[]{2,0},1);
        // The second jump can reach beyond the last index.
        check(new int[]{1, 5, 0, 0}, 2);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        var actual = jump(nums);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
