package org.learn.dsa.queues;

/**
 * Implement a first-in, first-out queue using two stacks. You may only use
 * stack operations on the underlying collections.
 * The queue starts empty. Calls to pop and peek occur only when it is non-empty.
 * Aim for amortized O(1) time per operation.
 *
 * Example: after push(10) and push(20), peek() returns 10 and pop()
 * removes and returns 10. The next peek() returns 20.
 */
public class QueueUsingTwoStacks {

    public void push(int value) {
        throw new UnsupportedOperationException("Implement push");
    }

    public int pop() {
        throw new UnsupportedOperationException("Implement pop");
    }

    public int peek() {
        throw new UnsupportedOperationException("Implement peek");
    }

    public boolean empty() {
        throw new UnsupportedOperationException("Implement empty");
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
