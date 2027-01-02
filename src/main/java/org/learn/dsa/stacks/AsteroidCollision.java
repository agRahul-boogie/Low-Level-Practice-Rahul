package org.learn.dsa.stacks;

import java.util.Arrays;
import java.util.Objects;
import java.util.Stack;

/**
 * Asteroid Collision
 *
 * Asteroids are ordered from left to right. Positive values move right and negative values
 * move left, all at the same speed. The magnitude gives the size. Return the survivors in
 * spatial order.
 *
 * <p>When two meet, the smaller disappears. Equal sizes destroy each other. A survivor
 * continues in its direction and may collide again. Values are nonzero with magnitude at
 * most 1,000.
 *
 * <p><b>Worked example</b>
 * <pre>
 * asteroids = [10, 2, -5]
 * Return  [10]
 * </pre>
 * The -5 asteroid destroys 2, then collides with 10 and disappears. The 10 survives. A
 * left-moving asteroid already to the left of a right-moving one simply moves away.
 *
 * <p><b>Another case</b>
 * <pre>
 * asteroids = [8, -8]
 * Return  []
 * </pre>
 */
public class AsteroidCollision {
    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int asteroid : asteroids) {
            if (asteroid > 0) {
                stack.push(asteroid);
            } else {
                while (!stack.isEmpty() && stack.peek() > 0 && Math.abs(asteroid) > stack.peek()) {
                    stack.pop();
                }
                if (!stack.isEmpty() && Math.abs(asteroid) == stack.peek()) {
                    stack.pop();
                } else if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(asteroid);
                }
            }
        }
        int[] arr = new int[stack.size()];
        int i = stack.size()-1;
        while(!stack.isEmpty()) {
            arr[i] = stack.pop();
            i--;
        }
        return arr;
    }

    public static void main(String[] args) {
        check(new int[]{10, 2, -5}, new int[]{10});
        check(new int[]{8, -8}, new int[]{});
        check(new int[]{-2, -1, 1, 2}, new int[]{-2, -1, 1, 2});
        check(new int[]{5, 10, -5}, new int[]{5, 10});
        System.out.println("All checks passed.");
    }

    private static void check(int[] asteroids, int[] expected) {
        var actual = asteroidCollision(asteroids);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
