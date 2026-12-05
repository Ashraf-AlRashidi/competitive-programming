/*
 * LeetCode 279. Perfect Squares  (Medium)
 * https://leetcode.com/problems/perfect-squares/
 *
 * Idea: dp[i] is the fewest squares summing to i, built from dp[i - j*j] + 1.
 * Time: O(n sqrt n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
        }
        return dp[n];
    }
}
