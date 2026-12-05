/*
 * LeetCode 300. Longest Increasing Subsequence  (Medium)
 * https://leetcode.com/problems/longest-increasing-subsequence/
 *
 * Idea: Patience sorting: keep the smallest possible tail for each length and binary search it.
 * Time: O(n log n)   Space: O(n)
 */

class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int x : nums) {
            int lo = 0, hi = size;
            while (lo < hi) { int m = (lo + hi) / 2; if (tails[m] < x) lo = m + 1; else hi = m; }
            tails[lo] = x;
            if (lo == size) size++;
        }
        return size;
    }
}
