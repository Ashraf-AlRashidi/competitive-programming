/*
 * LeetCode 322. Coin Change  (Medium)
 * https://leetcode.com/problems/coin-change/
 *
 * Idea: Unbounded knapsack: dp[amount] = 1 + min over coins of dp[amount - coin].
 * Time: O(amount*coins)   Space: O(amount)
 */

import java.util.*;
class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++)
            for (int c : coins) if (c <= i) dp[i] = Math.min(dp[i], dp[i - c] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
