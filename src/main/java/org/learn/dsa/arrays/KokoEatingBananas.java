package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Each pile contains a positive number of bananas. At a fixed integer speed k, Koko spends
 * each hour on one nonempty pile and eats up to k bananas from it. Any unused capacity that
 * hour is lost. Return the minimum k that finishes all the piles within h hours. The array
 * is non-empty and h ≥ piles.length. Pile sizes and h are positive int values.
 *
 * <p><strong>Example</strong>
 * <pre>
 * piles = [3, 6, 7, 11], h = 8  →  4
 * </pre>
 * At speed 4 the piles take 1, 2, 2 and 3 hours. At speed 3 they take 1, 2, 3 and 4 hours,
 * exceeding the deadline.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * piles = [1, 9], h = 2  →  9
 * </pre>
 * The first pile takes a whole hour even at high speed. Koko must finish the second pile in
 * the remaining hour.
 */
public class KokoEatingBananas {
    public static int minEatingSpeed(int[] piles, int h) {
        if(piles.length > h) {
            return -1;
        }
        int low =1;
        int high = Arrays.stream(piles).max().orElse(0);
        while(low<=high) {
            int mid = high - (high-low)/2;
            boolean canEat = canKokoFinish(piles, h, mid);
            if(canEat) {
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        return low;
    }

    public static boolean canKokoFinish(int[] piles, int h, int rate) {
        long hours=0;
        for(int i: piles) {
            hours += i%rate ==0? i/rate:i/rate+1;
            if(hours>h) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE, 4);
        check(new int[]{3, 6, 7, 11}, 8, 4);
        check(new int[]{30, 11, 23, 4, 20}, 5, 30);
        check(new int[]{30, 11, 23, 4, 20}, 6, 23);
        check(new int[]{8}, 3, 3);
        check(new int[]{1, 2, 3}, 6, 1);
        System.out.println("All checks passed.");
    }

    private static void check(int[] piles, int h, int expected) {
        int actual = minEatingSpeed(piles, h);
        if (expected != actual) {
            throw new AssertionError(Arrays.toString(piles) + ", h=" + h
                    + " expected " + expected + " but got " + actual);
        }
    }
}
