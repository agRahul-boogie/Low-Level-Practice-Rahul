package org.learn.dsa.stacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Decode String
 *
 * Expand an encoded message. A positive decimal count followed by a bracketed piece
 * repeats that entire piece the given number of times. Plain lowercase letters remain
 * unchanged.
 *
 * <p>Groups may nest or appear side by side. Counts can have several digits. The syntax is
 * valid and the decoded string fits in memory. Return the fully expanded text without
 * brackets or counts.
 *
 * <p><b>Worked example</b>
 * <pre>
 * encoded = "3[a2[c]]"
 * Return  "accaccacc"
 * </pre>
 * The inner 2[c] expands to cc. The outer piece is then acc, repeated three times.
 *
 * <p><b>Another case</b>
 * <pre>
 * encoded = "2[ab]x"
 * Return  "ababx"
 * </pre>
 */
public class DecodeString {
    /**
     * Rahul's single-stack approach, corrected with ChatGPT.
     * The stack holds unfinished input and complete decoded pieces. A closing bracket
     * finishes the innermost open group. Replace just that group with its expansion.
     *
     * <pre>
     * Input  2[a2[bc]]x      Stack shown from bottom to top
     * First ]                ["2", "[", "a", "bcbc"]
     * Second ]               ["abcbcabcbc"]
     * After x                ["abcbcabcbc", "x"]
     * </pre>
     * Popping the outer group gives "bcbc" before "a". Restore the order of those
     * pieces without reversing the letters inside "bcbc". For adjacent groups like
     * 2[a]3[b], the first result "aa" stays below the 3 and never gets repeated again.
     */
    public static String decodeString(String encoded) {
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < encoded.length(); i++) {
            char c = encoded.charAt(i);
            if (c != ']') {
                stack.push(String.valueOf(c));
                continue;
            }

            List<String> pieces = new ArrayList<>();
            while (!"[".equals(stack.peek())) {
                pieces.add(stack.pop());
            }
            stack.pop(); // Remove the matching '['.

            // Each digit was pushed separately. For 12[ab], we pop '2' before '1'.
            // Decoded pieces contain only letters, so a digit always belongs to a count.
            StringBuilder digits = new StringBuilder();
            while (!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {
                digits.append(stack.pop());
            }
            int count = Integer.parseInt(digits.reverse().toString());

            StringBuilder group = new StringBuilder();
            for (int j = pieces.size() - 1; j >= 0; j--) {
                group.append(pieces.get(j));
            }
            stack.push(group.toString().repeat(count));
        }

        // Stack iteration runs from bottom to top, already in left-to-right order.
        return String.join("", stack);
    }

    /**
     * ChatGPT's two-stack approach. Each open bracket pauses the surrounding group.
     * Save its prefix and the repeat count together, then build the inner text from scratch.
     * The two stacks always have one entry each per unmatched opening bracket.
     *
     * <pre>
     * Input  3[a2[c]]
     * First [     Save ("", 3) and start an empty group.
     * Second [    Save ("a", 2) and start another empty group.
     * First ]     Restore "a" and append "c" twice, giving "acc".
     * Second ]    Restore "" and append "acc" three times, giving "accaccacc".
     * </pre>
     * Each group is built in reading order. Deep nesting can copy the same decoded
     * letters at several levels, so one scan of the input can still involve many appends.
     */
    public static String decodeStringTwoStacks(String encoded) {
        Stack<Integer> counts = new Stack<>();
        Stack<StringBuilder> prefixes = new Stack<>();
        StringBuilder current = new StringBuilder();
        int number = 0;

        for (int i = 0; i < encoded.length(); i++) {
            char c = encoded.charAt(i);
            if (Character.isDigit(c)) {
                // Reading 1 then 2 builds 12. Reset only after saving the full count.
                number = number * 10 + (c - '0');
            } else if (c == '[') {
                counts.push(number);
                prefixes.push(current);
                // A new builder keeps the saved prefix intact.
                current = new StringBuilder();
                number = 0;
            } else if (c == ']') {
                int count = counts.pop();
                StringBuilder parent = prefixes.pop();
                for (int j = 0; j < count; j++) {
                    parent.append(current);
                }
                current = parent;
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }

    public static void main(String[] args) {
        check("3[a2[c]]", "accaccacc");
        check("2[ab]x", "ababx");
        check("10[z]", "zzzzzzzzzz");
        check("abc", "abc");
        check("a2[b]c", "abbc");
        check("2[a]3[b]", "aabbb");
        check("2[ab]xy", "ababxy");
        check("2[a2[bc]]x", "abcbcabcbcx");
        check("12[ab]", "ab".repeat(12));
        check("x2[ab3[c]d]yz", "xabcccdabcccdyz");
        System.out.println("All checks passed.");
    }

    private static void check(String encoded, String expected) {
        verify("decodeString", encoded, expected, decodeString(encoded));
        verify("decodeStringTwoStacks", encoded, expected, decodeStringTwoStacks(encoded));
    }

    private static void verify(String method, String encoded, String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(method + "(" + encoded + ") expected " + expected + " but got " + actual);
        }
    }
}
