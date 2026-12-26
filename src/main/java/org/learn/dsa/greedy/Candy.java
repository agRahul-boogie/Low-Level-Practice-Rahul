package org.learn.dsa.greedy;

import java.util.Arrays;

/**
 * <b>Candy</b>
 * <p>Children stand in a fixed line. ratings[i] is the rating of child i. Give every child at
 * least one whole candy. For each adjacent pair, the child with the higher rating must receive
 * strictly more candies. A child in the middle must satisfy both neighbors at once.
 *
 * <p>Return the smallest possible total. A rating gives an ordering within each adjacent pair. It
 * does not specify a candy count. Equal ratings impose no restriction.
 * <pre>
 * Ratings        1  3  4  3  2  1
 * Try            1  2  3  3  2  1    Invalid
 * Minimum        1  2  4  3  2  1    Return 13
 * </pre>
 * <p>The last three children need at least 3, 2 and 1 candies. The child rated 4 must beat the
 * adjacent child receiving 3, so that child needs at least 4. Giving both 3 would violate the
 * rule.
 *
 * <p>For [1, 2, 2], give [1, 2, 1] and return 4. The two equally rated children may receive
 * different amounts. For [1, 0, 2], give [2, 1, 2] and return 5. The two outer children never
 * compete directly.
 *
 * <p>There are at most 20,000 children. Aim for O(n) time. As a follow-up, compute the total in
 * O(1) extra space.
 */
public class Candy {
    /**
     * Rahul's solution — two passes, O(n) time and O(n) extra space.
     *
     * <p>How many candies would each child need if we checked only the neighbor
     * on the left? A higher rating forces one more candy than that neighbor has.
     * Otherwise we can start again at one. Store those answers in max[].
     * Repeat from the right using just one variable, last.
     *
     * <pre>
     * Ratings             1  3  4  3  2  1
     * From left (max)     1  2  3  1  1  1
     * From right (last)   1  1  4  3  2  1
     * Take the larger     1  2  4  3  2  1   total = 13
     * </pre>
     * The child rated 4 needs at least 3 candies from the left and 4 from the right.
     * Giving 4 satisfies both. Giving 3 would tie the next child despite a higher rating.
     */
    public static int candy(int[] ratings) {

        int[]max = new int[ratings.length];
        max[0] = 1;
        for(int i=1; i<ratings.length ; i++) {
            if(ratings[i] > ratings[i-1]){
                max[i] = max[i-1]+1;
            }
            else max[i] = 1;
        }
        int last = 1;
        int sum = max[ratings.length-1];
        for(int i=ratings.length-2; i>=0; i--) {
            if(ratings[i] > ratings[i+1]){
                last = last+1;
            }
            else last = 1;
            sum = sum + Math.max(last, max[i]);
        }
        return sum ;
    }

    /**
     * ChatGPT's solution — count runs in O(n) time and O(1) extra space.
     *
     * <p>Start with Rahul's table above. Give everyone one candy and subtract
     * that base from both rows. Where do we still need to compare two positive numbers?
     * Only at a peak, where a rise ends and a fall begins.
     *
     * <pre>
     * Ratings             1  3  4  3  2  1
     * Extras from left    0  1  2  0  0  0   two rises
     * Extras from right   0  0  3  2  1  0   three falls
     *                           ^ shared peak
     * </pre>
     *
     * <p><b>Why can we count a descent while walking forward?</b>
     * Imagine looking only at the falling part. Each new lower rating gets one
     * base candy and forces every earlier child in that descent up by one.
     * These are the right-side requirements before combining them with the left.
     * <pre>
     * Ratings seen       Extras needed       Increase in total
     * [4]                [0]                 0
     * [4,3]              [1,0]              +1
     * [4,3,2]            [2,1,0]            +2
     * [4,3,2,1]          [3,2,1,0]          +3
     * </pre>
     * So down counts how many earlier children need one more candy. Adding down
     * to the total saves us from going back to update each child.
     *
     * <p><b>Why subtract the smaller run?</b> At the peak we added 2 extras
     * from the rise and 3 from the fall. The first 2 of those 3 already satisfy
     * the rise. Remove the duplicate 2 and keep 3 extras plus the base candy.
     * <pre>
     * total = 6 base + (1 + 2) rising + (1 + 2 + 3) falling - 2 duplicated = 13
     * </pre>
     * A valley can end one run and start another. It needs zero extras from
     * either side, and its base candy was already counted once at the start.
     */
    public static int candyOptimised(int[] ratings) {
        int total = ratings.length; // Give everyone one candy, including every valley.
        int i = 1;

        // Each step advances i. The inner loops never revisit a completed run.
        while (i < ratings.length) {
            if (ratings[i] == ratings[i - 1]) {
                // In [1, 2, 2, 1] the two peaks belong to different children.
                // Keep both extras. The equal pair separates the runs.
                i++;
                continue;
            }

            int up = 0;
            int down = 0;
            while (i < ratings.length && ratings[i] > ratings[i - 1]) {
                // Each rise needs one more extra candy than the previous rise.
                up++;
                total += up;
                i++;
            }

            while (i < ratings.length && ratings[i] < ratings[i - 1]) {
                // On the third fall, add 3 for the three earlier children in this descent.
                down++;
                total += down;
                i++;
            }

            // up + down - min(up, down) leaves max(up, down) extras at the peak.
            // If only one slope exists, the correction is zero.
            total -= Math.min(up, down);
        }
        return total;
    }

    public static void main(String[] args) {
        check(new int[]{1, 0, 2}, 5);
        check(new int[]{1, 2, 2}, 4);
        check(new int[]{1, 2, 3, 2, 1}, 9);
        check(new int[]{4}, 1);
        check(new int[]{1, 3, 4, 3, 2, 1}, 13);
        check(new int[]{4, 3, 2, 1}, 10);
        check(new int[]{1, 2, 2, 1}, 6);
        check(new int[]{1, 3, 1, 2, 3, 1}, 10);
        System.out.println("All checks passed.");
    }

    private static void check(int[] ratings, int expected) {
        int twoPass = candy(ratings);
        int slopes = candyOptimised(ratings);
        if (twoPass != expected || slopes != expected) {
            throw new AssertionError(Arrays.toString(ratings) + " expected " + expected
                    + ", candy returned " + twoPass + ", candyOptimised returned " + slopes);
        }
    }
}
