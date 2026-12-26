package org.learn.dsa.stacks;

import java.util.Stack;

/**
 * Decide whether brackets is correctly balanced. The only allowed characters are the
 * opening and closing forms of round, square and curly brackets.
 *
 * <p>Every closing bracket must match the most recent opening bracket that is still
 * open. No closer may appear without its opener. All openers must be closed by the end.
 *
 * <p>Return true for a balanced string, including the empty string. Return false for
 * mismatched, missing or incorrectly nested brackets.
 *
 * <p><b>Worked example</b>
 * <pre>
 * "{[]}"  →  true
 * </pre>
 * The inner square brackets close before the outer braces. Consecutive complete pairs
 * such as ()[] are also valid.
 *
 * <p><b>Another case</b>
 * <pre>
 * "([)]"  →  false
 * </pre>
 * The closing parenthesis arrives while the square bracket is still open. Matching
 * counts alone do not guarantee correct nesting.
 */
public class ValidParentheses {

    public static boolean isValid(String brackets) {
        Stack<Character> st = new Stack<>();

        for (Character c : brackets.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            } else {
                if (st.isEmpty() || (c == ')' && st.peek() != '(') || (c == ']' && st.peek() != '[') || (c == '}' && st.peek() != '{')) {
                    return false;
                }
                st.pop();
            }
        }
        return st.isEmpty() ?true : false;
    }

    public static void main(String[] args) {
        check("", true);
        check("()[]{}", true);
        check("{[()]}", true);
        check("([)]", false);
        check("(]", false);
        check("](", false);
        check("(()", false);
        check("())", false);
        System.out.println("All checks passed.");
    }

    private static void check(String brackets, boolean expected) {
        boolean actual = isValid(brackets);
        if (expected != actual) {
            throw new AssertionError("Input \"" + brackets + "\" expected " + expected + " but got " + actual);
        }
    }
}
