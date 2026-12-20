package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Return the fewest edits needed to turn first into second. Each edit inserts, deletes, or
 * replaces one character. Each string contains up to 500 lowercase English letters and may
 * be empty.
 *
 * <p><strong>Example</strong>
 * <pre>
 * "horse" to "ros"  →  3
 * </pre>
 * One shortest sequence is horse → rorse → rose → ros. Replace h with r, delete the second
 * r, then delete e.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * "" to "cat"  →  3
 * </pre>
 * Each insertion adds one character. Equal strings already match and cost zero edits.
 */
public class EditDistance {
    public static int minDistance(String first, String second) {

        int[][] dp = new int[first.length()+1][second.length()+1];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));
        return editDistance(first, second, 0, 0, dp);
    }

    public static int editDistance(String first, String second, int i, int j, int[][] dp) {
        //
        if(i>first.length()-1 || j>second.length()-1 ) {
            return i>first.length()-1? second.length() - j:first.length() - i;
        }
        else if(dp[i][j] != -1) {
            return dp[i][j];
        }
        else {
            int l;
            if(first.charAt(i) == second.charAt(j)) {
                l =editDistance(first, second, i+1, j+1, dp);
            }
            else{
                l = 1+ Math.min(editDistance(first, second, i+1, j, dp),
                        Math.min(editDistance(first, second, i, j+1, dp),editDistance(first, second, i+1, j+1, dp)));
            }
            return dp[i][j] = l;
        }
    }

    public static void main(String[] args) {
        check("horse", "ros", 3);
        check("intention", "execution", 5);
        check("abc", "abc", 0);
        check("", "abc", 3);
        check("abc", "", 3);
        check("abc", "axc", 1);
        check("", "", 0);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String second, int expected) {
        int actual = minDistance(first, second);
        if (actual != expected) {
            String input = first + " -> " + second;
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
