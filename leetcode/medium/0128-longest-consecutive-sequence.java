/*
 * LeetCode 128. Longest Consecutive Sequence  (Medium)
 * https://leetcode.com/problems/longest-consecutive-sequence/
 *
 * Idea: Put the values in a set and only start counting from numbers whose predecessor is absent.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);
        int best = 0;
        for (int x : set) {
            if (set.contains(x - 1)) continue;
            int len = 1;
            while (set.contains(x + len)) len++;
            best = Math.max(best, len);
        }
        return best;
    }
}
