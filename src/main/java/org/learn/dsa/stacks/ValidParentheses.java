package org.learn.dsa.stacks;

import java.util.Stack;

/**
 * Given a string containing only parentheses, square brackets, and curly braces, return
 * whether every opening bracket is closed by a matching bracket in the correct nesting
 * order. The empty string is valid.
 *
 * <p><strong>Example</strong>
 * <pre>
 * "{[]}"  →  true
 * </pre>
 * The inner square brackets close before the outer braces. Consecutive complete pairs such
 * as ()[] are also valid.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * "([)]"  →  false
 * </pre>
 * The closing parenthesis arrives while the square bracket is still open. Matching counts
 * alone do not guarantee correct nesting.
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
