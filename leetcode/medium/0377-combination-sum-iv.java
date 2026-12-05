/*
 * LeetCode 377. Combination Sum IV  (Medium)
 * https://leetcode.com/problems/combination-sum-iv/
 *
 * Idea: Ordered DP: dp[t] sums dp[t - x] over every usable number.
 * Time: O(target*n)   Space: O(target)
 */

import java.util.*;
class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1]; dp[0] = 1;
        for (int t = 1; t <= target; t++)
            for (int x : nums)
                if (x <= t && dp[t] + (long) dp[t - x] <= Integer.MAX_VALUE) dp[t] += dp[t - x];
        return dp[target];
    }
}
