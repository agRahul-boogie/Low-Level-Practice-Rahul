package org.learn.dsa.queues;

import java.util.Stack;

/**
 * Build an initially empty queue of integers using two stacks. The oldest remaining
 * integer must leave first, even if other values have arrived since the last removal.
 *
 * <p>push(value) adds one item to the back. pop() removes and returns the front item.
 * peek() returns the same value that pop() would return but leaves it in place. empty()
 * returns true exactly when no items remain.
 *
 * <p>On each underlying stack you may push, inspect or remove the top item, and check
 * its size or whether it is empty. Direct access to the bottom or middle is forbidden.
 *
 * <p>Calls to pop and peek always have an item available. Aim for O(1) amortized time
 * per operation, meaning O(n) total time for n calls.
 *
 * <p><b>Worked example</b>
 * <pre>
 * push(10)
 * push(20)
 * peek()  →  10
 * pop()   →  10
 * peek()  →  20
 * </pre>
 * push adds to the back. peek reads the front without removing it. pop removes and
 * returns the oldest remaining value.
 *
 * <p><b>Continuing the example</b>
 * <pre>
 * push(30)
 * pop()    →  20
 * pop()    →  30
 * empty()  →  true
 * </pre>
 * Continue with 20 still in the queue. A new arrival must wait behind it. empty returns
 * true only after the last value leaves.
 */
public class QueueUsingTwoStacks {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();


    public void push(int value) {
        s1.push(value);
    }

    public int pop() {
        reArrange();
        return s2.pop();
    }

    public int peek() {
        reArrange();
        return s2.peek();
    }

    private void reArrange() {
        if(s2.empty()) {
            while(!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    public boolean empty() {
        return s2.isEmpty() && s1.empty();
    }

    public static void main(String[] args) {
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();
        if (!queue.empty()) {
            throw new AssertionError("A new queue should be empty");
        }

        queue.push(10);
        queue.push(20);
        check("first peek", 10, queue.peek());
        check("repeated peek", 10, queue.peek());
        queue.push(30);
        check("first pop", 10, queue.pop());
        check("second pop", 20, queue.pop());
        queue.push(40);
        check("peek after interleaving", 30, queue.peek());
        check("third pop", 30, queue.pop());
        check("fourth pop", 40, queue.pop());

        if (!queue.empty()) {
            throw new AssertionError("The queue should be empty after all values are popped");
        }
        queue.push(-1);
        if (queue.empty()) {
            throw new AssertionError("A refilled queue should contain one value");
        }
        check("pop after refill", -1, queue.pop());
        System.out.println("All checks passed.");
    }

    private static void check(String operation, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(operation + " expected " + expected + " but got " + actual);
        }
    }
}
