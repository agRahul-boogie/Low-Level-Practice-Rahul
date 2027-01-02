package org.learn.test;

/*
Given a string s, return the longest palindromic substring in s.

Example 1:

Input: s = "babad"

Output: "bab"

Explanation: "aba" is also a valid answer.

Example 2:

Input: s = "cbbd"

Output: "bb"
 */
public class LargestCommonSubstring {
    static String sol ="";
    public static void main(String[] args) {
        String a = "cbbd";
//                    "dbbc"
        String b = new StringBuilder(a).reverse().toString();
        System.out.println(largestSubstring(a, b, 0, 0, ""));

    }

    public static String largestSubstring(String a, String b, int i, int j, String ans) {

        if(i>= a.length() || j>=b.length()) {
            return ans + "";
        }
        else {
            if(a.charAt(i) == b.charAt(j)) {
                String x = largestSubstring(a, b, i+1, j+1,new String(ans+a.charAt(i)));
                sol = sol.length() < x.length() ? x: sol;
            }
            else {
               String y= largestSubstring(a, b, i+1, j, "");
                String z = largestSubstring(a, b, i, j+1, "");
                String res = y.length() > z.length() ? y :z;
                sol = sol.length() < res.length() ? res: sol;
            }
        }
        return sol;

    }
}
