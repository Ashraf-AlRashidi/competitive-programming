/*
 * LeetCode 213. House Robber II  (Medium)
 * https://leetcode.com/problems/house-robber-ii/
 *
 * Idea: The ring breaks into two linear robberies: skip the last house or skip the first, take the better.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        return Math.max(go(nums, 0, n - 2), go(nums, 1, n - 1));
    }
    private int go(int[] a, int lo, int hi) {
        int prev = 0, cur = 0;
        for (int i = lo; i <= hi; i++) { int t = Math.max(cur, prev + a[i]); prev = cur; cur = t; }
        return cur;
    }
}
