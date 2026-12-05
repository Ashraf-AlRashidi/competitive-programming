/*
 * LeetCode 217. Contains Duplicate  (Easy)
 * https://leetcode.com/problems/contains-duplicate/
 *
 * Idea: A set that refuses an insert means the value already appeared.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public boolean containsDuplicate(int[] nums) {
        java.util.HashSet<Integer> seen = new java.util.HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {
                return true;
            }
        }
        return false;
    }
}
