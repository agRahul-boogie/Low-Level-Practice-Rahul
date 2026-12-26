package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * A message was encoded by replacing A with 1, B with 2, and so on through Z with 26.
 * The separators were removed. Count how many original messages could produce digits.
 *
 * <p>Split the entire string into consecutive codes from 1 through 26. Each digit must
 * appear in exactly one code. Zero can occur in 10 or 20, but a code cannot begin with
 * zero.
 *
 * <p>The string contains 1 to 45 digits. Return 0 if there is no valid split.
 *
 * <p><b>Worked example</b>
 * <pre>
 * "226"  →  3
 * </pre>
 * The splits 2/2/6, 22/6 and 2/26 spell BBF, VF and BZ. Every digit must belong to
 * exactly one code.
 *
 * <p><b>Another case</b>
 * <pre>
 * "106"  →  1
 * </pre>
 * Only 10/6 works. A zero cannot stand alone and 06 is invalid. The entire input "06"
 * therefore returns 0.
 */
public class DecodeWays {
    public static int numDecodings(String digits) {
        int[] dp = new int[digits.length()];
        Arrays.fill(dp , -1);

        return numDecodings(digits, 0, dp);
    }

    public static int numDecodings(String digits, int index, int[]dp) {
        int ans =0;
        if(index==digits.length()) {
            return 1;
        }
        else if(digits.charAt(index) =='0') {
           ans =0;
        }
        else if(dp[index] != -1){
            ans = dp[index];
        }
        else {
            int y = Integer.parseInt(digits.substring(index, index+1));
            if(index + 1<digits.length()) {
                int x = Integer.parseInt(digits.substring(index, index + 2));
                if(x>=10 && x<=26) ans = numDecodings(digits, index+2, dp);;
            }
            if(y!=0) ans = ans + numDecodings(digits, index+1, dp);
        }
        return dp[index] = ans;
    }

    public static int numDecodings1(String digits, int index, int[]dp) {
        int ans =0;
        if(index>=digits.length()) {
            return 0;
        }
        else if(index == digits.length()-2) {
            int x = Integer.parseInt(digits.substring(index, index+2));
            int y = Integer.parseInt(digits.substring(index, index+1));

            if(x>=10 && x<=26) ans = 1;
            if(y!=0) ans = ans + numDecodings(digits, index+1, dp);

        }
        else if(index == digits.length()-1) {
            int y = Integer.parseInt(digits.substring(index, index+1));
            if(y!=0) ans = 1;
        }
        else if(dp[index] != -1){
            ans = dp[index];
        }
        else {
            int x = Integer.parseInt(digits.substring(index, index + 2));
            int y = Integer.parseInt(digits.substring(index, index+1));

            if(x>=10 && x<=26) ans = numDecodings(digits, index+2, dp);;
            if(y!=0) ans = ans + numDecodings(digits, index+1, dp);
        }
        return dp[index] = ans;
    }

    public static void main(String[] args) {
        check("226", 3);
        check("06", 0);
        check("10", 1);
        check("100", 0);
        check("11106", 2);
        check("27", 1);
        System.out.println("All checks passed.");
    }

    private static void check(String digits, int expected) {
        int actual = numDecodings(digits);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{digits});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
