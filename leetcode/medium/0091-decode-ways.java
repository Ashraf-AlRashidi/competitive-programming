/*
 * LeetCode 91. Decode Ways  (Medium)
 * https://leetcode.com/problems/decode-ways/
 *
 * Idea: DP where a digit contributes dp[i-1] and a valid two-digit group adds dp[i-2].
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 2; i <= n; i++) {
            if (s.charAt(i - 1) != '0') dp[i] += dp[i - 1];
            int two = Integer.parseInt(s.substring(i - 2, i));
            if (two >= 10 && two <= 26) dp[i] += dp[i - 2];
        }
        return dp[n];
    }
}
