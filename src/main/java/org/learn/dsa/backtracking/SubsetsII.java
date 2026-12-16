package org.learn.dsa.backtracking;

/**
 * Return all distinct subsets of nums, which may contain duplicates.
 * The empty subset is included. Output order does not matter. The array can
 * contain 0 to 10 elements.
 *
 * Example: [1, 2, 2] returns [], [1], [2], [1, 2], [2, 2], and
 * [1, 2, 2]. Picking either single 2 gives the same subset [2].
 */
public class SubsetsII {
    public static java.util.List<java.util.List<Integer>> subsetsWithDup(int[] nums) {
        throw new UnsupportedOperationException("Implement subsetsWithDup");
    }

    public static void main(String[] args) {
        check(new int[]{1,2,2}, java.util.Set.of(
                java.util.List.of(), java.util.List.of(1), java.util.List.of(2),
                java.util.List.of(1,2), java.util.List.of(2,2), java.util.List.of(1,2,2)));
        check(new int[]{2,1,2}, java.util.Set.of(
                java.util.List.of(), java.util.List.of(1), java.util.List.of(2),
                java.util.List.of(1,2), java.util.List.of(2,2), java.util.List.of(1,2,2)));
        check(new int[]{0,0,0}, java.util.Set.of(
                java.util.List.of(), java.util.List.of(0), java.util.List.of(0,0), java.util.List.of(0,0,0)));
        check(new int[]{}, java.util.Set.of(java.util.List.of()));
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, java.util.Set<java.util.List<Integer>> expected) {
        var actual = subsetsWithDup(nums);
        var normalized = new java.util.HashSet<java.util.List<Integer>>();
        for (var subset : actual) normalized.add(subset.stream().sorted().toList());
        if (actual.size() != normalized.size() || !normalized.equals(expected)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
