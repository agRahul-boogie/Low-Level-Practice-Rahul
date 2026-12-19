package org.learn.dsa.stacks;

import java.util.Stack;

/**
 * Implement a stack with push, pop, top, and getMin in O(1) time per operation. The stack
 * starts empty. Calls to pop, top, and getMin always occur on a non-empty stack. Values can
 * be negative or repeated.
 *
 * <p><strong>Example</strong>
 * <pre>
 * push(5)
 * push(-2)
 * push(3)
 * top()     →  3
 * getMin()  →  -2
 * </pre>
 * push adds a value on top. top reads the most recent remaining value. getMin reads the
 * smallest value anywhere in the stack. Both queries leave the stack unchanged.
 *
 * <p><strong>Continuing with the same stack</strong>
 * <pre>
 * push(-2)
 * pop()
 * getMin()  →  -2
 * pop()
 * pop()
 * getMin()  →  5
 * </pre>
 * Continue from the first example. Each pop removes just the top entry. Removing one copy of
 * the minimum leaves the earlier copy until it too is popped.
 */
public class MinStack {
    Stack<Long> st = new Stack<>();
    long min;

    public void push(int value) {
        if(st.isEmpty()) {
            st.push((long) value);
            min = value;
            return;
        }
        if(value > min) {
            st.push((long) value);
        }
        else {
            st.push(2L*value - min);
            min = value;
        }
    }

    public void pop() {
        if(st.peek() < min) {
            min = 2L*min - st.peek();
            st.pop();
        }
        else{
            st.pop();
        }
    }

    public int top() {
        if(st.peek() < min) {
            return (int) min;

        }
        else{
            return Math.toIntExact(st.peek());
        }
    }

    public int getMin() {
        return (int) min;
    }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(2);
        stack.push(4);
        check("top after push", 4, stack.top());
        check("minimum after push", 2, stack.getMin());

        stack.pop();
        stack.pop();
        check("top after popping one duplicate", 2, stack.top());
        check("minimum after popping one duplicate", 2, stack.getMin());

        stack.pop();
        check("minimum after popping both duplicates", 5, stack.getMin());
        stack.pop();

        stack.push(Integer.MIN_VALUE);
        stack.push(Integer.MAX_VALUE);
        check("top after refilling", Integer.MAX_VALUE, stack.top());
        check("minimum after refilling", Integer.MIN_VALUE, stack.getMin());

        MinStack extremes = new MinStack();
        extremes.push(0);
        extremes.push(Integer.MIN_VALUE);
        check("top after encoding minimum int", Integer.MIN_VALUE, extremes.top());
        check("minimum after encoding minimum int", Integer.MIN_VALUE, extremes.getMin());
        extremes.pop();
        check("minimum after restoring zero", 0, extremes.getMin());
        System.out.println("All checks passed.");
    }

    private static void check(String operation, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(operation + " expected " + expected + " but got " + actual);
        }
    }
}
