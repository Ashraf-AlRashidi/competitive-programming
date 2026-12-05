/*
 * LeetCode 198. House Robber  (Medium)
 * https://leetcode.com/problems/house-robber/
 *
 * Idea: dp[i] = max(dp[i-1], dp[i-2] + nums[i]) with two rolling variables.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int rob(int[] nums) {
        int a = 0, b = 0;
        for (int x : nums) { int t = Math.max(b, a + x); a = b; b = t; }
        return b;
    }
}
