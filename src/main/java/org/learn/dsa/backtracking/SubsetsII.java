package org.learn.dsa.backtracking;


import java.util.*;

/**
 * Return all distinct subsets of nums, which may contain duplicates. The empty subset is
 * included. Output order does not matter. The array can contain 0 to 10 elements.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [1, 2, 2]  →  [[], [1], [2], [1, 2], [2, 2], [1, 2, 2]]
 * </pre>
 * Either occurrence can supply a single 2. Using both produces a different subset, [2, 2].
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [2, 1, 2]  →  the same six subsets
 * </pre>
 * Reordering a subset does not change it. The empty input has exactly one subset, the empty
 * list.
 */
public class SubsetsII {
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        subsetsWithDup(nums, 0, new ArrayList<>(), ans);
        return new ArrayList<>(ans);
    }

    private static void subsetsWithDup(int[] nums, int index, List<Integer> current, Set<List<Integer>> ans) {

        if(index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        subsetsWithDup(nums, index+1, current, ans);
        current.removeLast();
        subsetsWithDup(nums, index+1, current, ans);
    }

    public static void main(String[] args) {
        check(new int[]{1,2,2}, Set.of(
                List.of(), List.of(1), List.of(2),
                List.of(1,2), List.of(2,2), List.of(1,2,2)));
        check(new int[]{2,1,2}, Set.of(
                List.of(), List.of(1), List.of(2),
                List.of(1,2), List.of(2,2), List.of(1,2,2)));
        check(new int[]{0,0,0}, Set.of(
                List.of(), List.of(0), List.of(0,0), List.of(0,0,0)));
        check(new int[]{}, Set.of(List.of()));
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, Set<List<Integer>> expected) {
        var actual = subsetsWithDup(nums);
        var normalized = new HashSet<List<Integer>>();
        for (var subset : actual) normalized.add(subset.stream().sorted().toList());
        if (actual.size() != normalized.size() || !normalized.equals(expected)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
