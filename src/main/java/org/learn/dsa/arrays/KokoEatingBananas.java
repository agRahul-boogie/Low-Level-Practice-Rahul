package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Koko has h hours to eat every banana in piles. Each entry is the number of bananas in
 * one pile. Return the smallest positive integer speed k that lets her finish by the
 * deadline.
 *
 * <p>Koko picks one speed for the whole task. Each hour she chooses one unfinished pile
 * and eats up to k bananas from it. If she finishes early, she must wait until the next
 * hour to start another pile.
 *
 * <p>For example, 7 bananas at speed 3 require three hours, with 3, 3 and 1 eaten. The
 * nonempty array contains positive int values. The positive int h is at least the number
 * of piles.
 *
 * <p><b>Worked example</b>
 * <pre>
 * piles = [3, 6, 7, 11], h = 8  →  4
 * </pre>
 * At speed 4 the piles take 1, 2, 2 and 3 hours. At speed 3 they take 1, 2, 3 and 4
 * hours, exceeding the deadline.
 *
 * <p><b>Another case</b>
 * <pre>
 * piles = [1, 9], h = 2  →  9
 * </pre>
 * The first pile takes a whole hour even at high speed. Koko must finish the second pile
 * in the remaining hour.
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
