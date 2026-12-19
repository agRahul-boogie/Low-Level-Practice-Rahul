package org.learn.dsa.dp;

import java.util.Arrays;
import java.util.List;

/**
 * Return whether text can be split into one or more dictionary words.
 * Words can be reused. The text has 1 to 300 lowercase English letters.
 * The dictionary contains 1 to 1,000 non-empty lowercase words, each at
 * most 20 characters long.
 *
 * Example: "applepenapple" with ["apple","pen"] returns true.
 */
public class WordBreak {
    public static boolean wordBreak(String text, List<String> dictionary) {

        Boolean[] dp = new Boolean[text.length()+1];
//        Arrays.fill(dp,-1);
        return wordBreak(text, dictionary, 0, dp);
    }

    private static Boolean wordBreak(String text, List<String> dictionary, int index, Boolean[] dp) {

        if(index == text.length()) return Boolean.TRUE;
        else if(dp[index] != null) {
            return dp[index];
        }
        else {
            Boolean ans = false;
            for(int j = index+1; j<=text.length(); j++) {
                if(dictionary.contains(text.substring(index, j)) && wordBreak(text, dictionary, j, dp)) {
                   ans = true;
                    break;
                }
            }
            dp[index] = ans;
            return ans;
        }
    }

    public static void main(String[] args) {
        check("leetcode", List.of("leet", "code"), true);
        check("applepenapple", List.of("apple", "pen"), true);
        check("catsandog", List.of("cats", "dog", "sand", "and", "cat"), false);
        check("cars", List.of("car", "ca", "rs"), true);
        check("a", List.of("b"), false);
        System.out.println("All checks passed.");
    }

    private static void check(String text, List<String> dictionary, boolean expected) {
        boolean actual = wordBreak(text, dictionary);
        if (actual != expected) {
            String input = Arrays.deepToString(new Object[]{text, dictionary});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
