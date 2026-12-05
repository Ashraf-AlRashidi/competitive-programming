/*
 * LeetCode 62. Unique Paths  (Medium)
 * https://leetcode.com/problems/unique-paths/
 *
 * Idea: Grid DP: every cell is the sum of the paths to the cell above and the cell to the left.
 * Time: O(m*n)   Space: O(m*n)
 */

class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) dp[i][0] = 1;
        for (int j = 0; j < n; j++) dp[0][j] = 1;
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++) dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
        return dp[m - 1][n - 1];
    }
}
